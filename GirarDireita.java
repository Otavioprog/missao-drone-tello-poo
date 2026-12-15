package dronepoo2;

public class GirarDireita extends AcaoDeVoo {
    private final int graus;

    public GirarDireita(int graus) {
        if(graus<1 ||graus> 360){
           throw new ParametroInvalidoException("Os graus devem estar entre 1 e 360.");
        }
        this.graus = graus;
    }

    @Override
    public void executar(Drone drone) throws FalhaComunicacaoException {
         drone.girarDireita(this.graus);
    }

    @Override
    public String getDescricao() {
        return "Girar a Direita " + graus + " graus";
    }

    public int getGraus() {
        return graus;
    }
}
