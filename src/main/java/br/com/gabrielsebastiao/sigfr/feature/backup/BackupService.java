package br.com.gabrielsebastiao.sigfr.feature.backup;

import br.com.gabrielsebastiao.sigfr.feature.atendimento.AtendimentoEntity;
import br.com.gabrielsebastiao.sigfr.feature.atendimento.AtendimentoRepository;
import br.com.gabrielsebastiao.sigfr.feature.mesa.MesaEntity;
import br.com.gabrielsebastiao.sigfr.feature.mesa.MesaRepository;
import br.com.gabrielsebastiao.sigfr.infrastructure.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class BackupService {

    private final AtendimentoRepository atendimentoRepository;
    private final MesaRepository mesaRepository;

    private static final String[] CSV_HEADERS = {"ID", "MesaID", "NomeCliente", "HorarioInicio", "HorarioFim"};

    @Transactional(readOnly = true)
    public void exportarAtendimentosCsv(Writer writer) {
        try (Stream<AtendimentoEntity> atendimentos = atendimentoRepository.readAllBy();
             CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT.builder().setHeader(CSV_HEADERS).build())) {
            
            atendimentos.forEach(atendimento -> {
                try {
                    csvPrinter.printRecord(
                            atendimento.getId(),
                            atendimento.getMesa().getId(),
                            atendimento.getNomeCliente(),
                            atendimento.getHorarioInicio() != null ? atendimento.getHorarioInicio().toString() : "",
                            atendimento.getHorarioFim() != null ? atendimento.getHorarioFim().toString() : ""
                    );
                } catch (IOException e) {
                    throw new RuntimeException("Erro ao escrever registro CSV: " + e.getMessage());
                }
            });

        } catch (IOException e) {
            throw new RegraNegocioException("Erro ao exportar arquivo CSV: " + e.getMessage());
        }
    }

    @Transactional
    public void importarAtendimentosCsv(MultipartFile file) {
        if (file.isEmpty()) {
            throw new RegraNegocioException("O arquivo enviado está vazio.");
        }

        try (BufferedReader fileReader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));
             CSVParser csvParser = new CSVParser(fileReader, CSVFormat.DEFAULT.builder().setHeader(CSV_HEADERS).setSkipHeaderRecord(true).build())) {

            for (CSVRecord csvRecord : csvParser) {
                Long mesaId = Long.parseLong(csvRecord.get("MesaID"));
                String nomeCliente = csvRecord.get("NomeCliente");
                String horarioInicioStr = csvRecord.get("HorarioInicio");
                String horarioFimStr = csvRecord.get("HorarioFim");

                Long csvId = Long.parseLong(csvRecord.get("ID"));
                MesaEntity mesa = mesaRepository.findById(mesaId)
                        .orElseThrow(() -> new RegraNegocioException("Mesa não encontrada com ID: " + mesaId));

                AtendimentoEntity atendimento = atendimentoRepository.findById(csvId).orElse(new AtendimentoEntity());
                atendimento.setId(csvId);
                atendimento.setMesa(mesa);
                atendimento.setNomeCliente(nomeCliente);
                
                if (horarioInicioStr != null && !horarioInicioStr.isBlank()) {
                    atendimento.setHorarioInicio(LocalDateTime.parse(horarioInicioStr));
                }

                if (horarioFimStr != null && !horarioFimStr.isBlank()) {
                    atendimento.setHorarioFim(LocalDateTime.parse(horarioFimStr));
                }

                atendimentoRepository.save(atendimento);
            }
        } catch (Exception e) {
            throw new RegraNegocioException("Erro ao processar arquivo CSV. A operação foi revertida. Detalhes: " + e.getMessage());
        }
    }
}
