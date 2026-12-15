package dronepoo2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class RelatorioMissao {

    public static class Registro {
        private final LocalDateTime timestamp;
        private final String acao;
        private final String parametro;
        private final String resultado;

        public Registro(String acao, String parametro, String resultado) {
            this.timestamp = LocalDateTime.now();
            this.acao = acao;
            this.parametro = parametro;
            this.resultado = resultado;
        }

        @Override
        public String toString() {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            return String.format("[%s] %s | Param: %s | Status: %s", timestamp.format(fmt), acao, parametro, resultado);
        }

        public String toCsv() {
            return String.format("%s,%s,%s,%s", timestamp, acao, parametro, resultado);
        }
    }

    private final List<Registro> registros = new ArrayList<>();

    public void registrar(String acao, String parametro, String resultado) {
        Registro registro = new Registro(acao, parametro, resultado);
        registros.add(registro);
        System.out.println(registro.toString());
    }

    public void salvarArquivo(String caminhoCompleto) {
        try {
            java.nio.file.Path caminho = java.nio.file.Path.of(caminhoCompleto);
            if (caminho.getParent() != null) {
                java.nio.file.Files.createDirectories(caminho.getParent());
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho.toFile()))) {
                writer.write("timestamp,acao,parametro,resultado");
                writer.newLine();

                for (Registro registro : registros) {
                    writer.write(registro.toCsv());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar relatório: " + e.getMessage());
        }
    }
}