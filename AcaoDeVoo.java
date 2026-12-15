package dronepoo2;

public abstract class AcaoDeVoo {
    public abstract void executar(Drone drone) throws FalhaComunicacaoException;
    public abstract String getDescricao();
}
