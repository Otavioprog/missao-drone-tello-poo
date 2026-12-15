package dronepoo2;

public class Pousar extends AcaoDeVoo {
    @Override
    public void executar(Drone drone) throws FalhaComunicacaoException {
        drone.pousar();
    }

    @Override
    public String getDescricao() {
        return "Pousar (land)";
    }
}
