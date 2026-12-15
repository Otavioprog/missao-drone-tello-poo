package dronepoo2;

public class Avancar extends AcaoDeVoo {
    private final int centimetros;

    public Avancar(int centimetros) {
        if(centimetros<20||centimetros>500){
            throw new ParametroInvalidoException("Distância inválida: " + centimetros + " cm (permitido: 20 a 500 cm)");
       
        }
        this.centimetros = centimetros;

    }

    @Override
    public void executar(Drone drone) throws FalhaComunicacaoException {
        drone.avancar(centimetros);
    }

    @Override
    public String getDescricao() {
        return "Avancar " + centimetros + " cm";
    }

    public int getCentimetros() {
        return centimetros;
    }
}
