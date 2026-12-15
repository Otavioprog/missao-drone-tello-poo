package dronepoo2;

public class DroneSimulado implements Drone {
    private int x = 0;
    private int y = 0;
    private int angulo = 0; // 0=Norte, 90=Leste, 180=Sul, 270=Oeste
    private int bateria;
    private boolean emVoo = false;
    private int contadorAvancos = 0;
    private final int avancoParaFalhar;

    public DroneSimulado(int bateriaInicial, int avancoParaFalhar) {
        this.bateria = bateriaInicial;
        this.avancoParaFalhar = avancoParaFalhar;
    }

    @Override
    public void conectar() throws FalhaComunicacaoException {
        // Imprimi status de inicialização do simulador
        System.out.println("[SIMULADOR] Conectado e Pronto Para A missao");
    }

    @Override
    public int consultarBateria() throws FalhaComunicacaoException {
        return this.bateria;
    }

    @Override
    public void decolar() throws FalhaComunicacaoException {
        //  Valida se já está em voo; se não, setar emVoo = true e decrementar bateria em 2%
        if(!emVoo){
            emVoo=true;
            bateria= Math.max(0, bateria - 2);
            System.out.println("[SIMULADOR] Drone decolou Bateria: " + bateria + "%");
        }
    }

    @Override
    public void avancar(int centimetros) throws FalhaComunicacaoException {
        contadorAvancos++;
        if (avancoParaFalhar > 0 && contadorAvancos == avancoParaFalhar){
            throw new FalhaComunicacaoException("Timeout ao avancar", "forward " + centimetros, false);
        }
        switch (angulo) {
            case 0 -> y += centimetros;
            case 90 -> x += centimetros;
            case 180 -> y -= centimetros;
            case 270 -> x -= centimetros;
            default -> y += centimetros;
        }

        int consumo = Math.max(1,centimetros / 50);
        bateria= Math.max(0,bateria - consumo);
        System.out.println("[SIMULADOR] Avançou " + centimetros + " cm -> Posição (" + x + ", " + y + ") | Bateria: " + bateria + "%");
        }

    @Override
    public void girarDireita(int graus) throws FalhaComunicacaoException {
        angulo = (angulo+ graus) % 360;
        bateria = Math.max(0, bateria - 1);
        System.out.println( "[SIMULADOR] Girou " + graus + "° -> Ângulo atual: " + angulo + "° | Bateria: " + bateria + "%");
    }

    @Override
    public void pousar() throws FalhaComunicacaoException {
       emVoo = false;
       System.out.println("[SIMULADOR] Drone pousou na posição (" + x + ", " + y + ").");

    }
}
