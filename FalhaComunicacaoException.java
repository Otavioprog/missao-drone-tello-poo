package dronepoo2;

public class FalhaComunicacaoException extends Exception {
    private final String comando;
    private final boolean confirmado;

    public FalhaComunicacaoException(String mensagem, String comando, boolean confirmado) {
        super(mensagem);
        this.comando = comando;
        this.confirmado = confirmado;
    }

    public String getComando() {
        return comando;
    }

    public boolean isConfirmado() {
        return confirmado;
    }
}