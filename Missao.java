package dronepoo2;

import java.util.ArrayList;
import java.util.List;

public class Missao {
    private final int comprimento;
    private final int largura;
    private final List<AcaoDeVoo> planoDeVoo = new ArrayList<>();
    private final RelatorioMissao relatorio = new RelatorioMissao();

    public Missao(int comprimento, int largura) {
        if (comprimento < 20 || comprimento > 500 || largura < 20 || largura > 500) {
            throw new ParametroInvalidoException("Comprimento e largura devem estar entre 20 e 500 cm.");
        }
        this.comprimento = comprimento;
        this.largura = largura;
        montarSequenciaRetangular();
    }

    private void montarSequenciaRetangular() {
        planoDeVoo.add(new Decolar());

        for (int lado = 0; lado < 4; lado++) {
            int distancia = (lado % 2 == 0) ? comprimento : largura;
            planoDeVoo.add(new Avancar(distancia));
            planoDeVoo.add(new GirarDireita(90));
        }

        planoDeVoo.add(new Pousar());
    }

    public void executar(Drone drone) {
        try {
            drone.conectar();
            int bateria = drone.consultarBateria();
            if (bateria < 30) {
                relatorio.registrar("VERIFICAR_BATERIA", bateria + "%", "ABORTADA: Bateria abaixo de 30%");
                salvarRelatorioPadrao();
                return;
            }
        } catch (FalhaComunicacaoException e) {
            relatorio.registrar("CONEXAO_OU_BATERIA", e.getComando(), "FALHA: " + e.getMessage());
            salvarRelatorioPadrao();
            return;
        }

        for (AcaoDeVoo acao : planoDeVoo) {
            try {
                acao.executar(drone);
                relatorio.registrar(acao.getDescricao(), "-", "SUCESSO");
            } catch (FalhaComunicacaoException e) {
                relatorio.registrar(acao.getDescricao(), e.getComando(), "FALHA: " + e.getMessage());
                try {
                    drone.pousar();
                } catch (Exception ignored) {
                }
                break;
            }
        }

        salvarRelatorioPadrao();
    }

    private void salvarRelatorioPadrao() {
        String timestamp = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        relatorio.salvarArquivo("relatorios/missao_" + timestamp + ".csv");
    }

    public List<AcaoDeVoo> getPlanoDeVoo() {
        return planoDeVoo;
    }
}