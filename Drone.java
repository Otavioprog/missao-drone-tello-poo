package dronepoo2;

public interface Drone {
    void conectar() throws FalhaComunicacaoException;
    int consultarBateria() throws FalhaComunicacaoException;
    void decolar() throws FalhaComunicacaoException;
    void avancar(int centimetros) throws FalhaComunicacaoException;
    void girarDireita(int graus) throws FalhaComunicacaoException;
    void pousar() throws FalhaComunicacaoException;
}
