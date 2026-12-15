package dronepoo2;

public class Decolar extends AcaoDeVoo {
    @Override
    public void executar(Drone drone) throws FalhaComunicacaoException {
        drone.decolar();
    }

    @Override
    public String getDescricao() {
        return "Decolar (takeoff)";
    }
}
