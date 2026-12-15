package dronepoo2;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

public class DroneTello implements Drone {
    private static final String IP = "192.168.10.1";
    private static final int PORTA = 8889;
    private static final int TIMEOUT_MS = 5000;

    private DatagramSocket socket;
    private InetAddress enderecoIp;

    public DroneTello() {
    }

    private synchronized String enviarComando(String comando) throws FalhaComunicacaoException {
        if (socket == null || enderecoIp == null) {
            throw new FalhaComunicacaoException("Drone não conectado (socket não inicializado)", comando, false);
        }

        try {
            byte[] dadosEnvio = comando.getBytes();
            DatagramPacket packetEnvio = new DatagramPacket(dadosEnvio, dadosEnvio.length, enderecoIp, PORTA);
            socket.send(packetEnvio);

            byte[] bufferRecepcao = new byte[1024];
            DatagramPacket packetResposta = new DatagramPacket(bufferRecepcao, bufferRecepcao.length);
            socket.receive(packetResposta);

            String resposta = new String(packetResposta.getData(), 0, packetResposta.getLength()).trim();
            if (resposta.toLowerCase().contains("error")) {
                throw new FalhaComunicacaoException("Erro retornado pelo Tello: " + resposta, comando, true);
            }
            return resposta;
        } catch (SocketTimeoutException e) {
            throw new FalhaComunicacaoException("Timeout ao aguardar resposta do Tello", comando, false);
        } catch (IOException e) {
            throw new FalhaComunicacaoException("Falha de comunicação UDP: " + e.getMessage(), comando, false);
        }
    }

    @Override
    public void conectar() throws FalhaComunicacaoException {
        try {
            socket = new DatagramSocket();
            enderecoIp = InetAddress.getByName(IP);
            socket.setSoTimeout(TIMEOUT_MS);
            enviarComando("command");
        } catch (SocketException | UnknownHostException e) {
            throw new FalhaComunicacaoException("Não foi possível inicializar a conexão UDP: " + e.getMessage(), "command", false);
        }
    }

    @Override
    public int consultarBateria() throws FalhaComunicacaoException {
        String resposta = enviarComando("battery?").trim();
        try {
            return Integer.parseInt(resposta);
        } catch (NumberFormatException e) {
            throw new FalhaComunicacaoException("Resposta de bateria inválida: " + resposta, "battery?", true);
        }
    }

    @Override
    public void decolar() throws FalhaComunicacaoException {
        enviarComando("takeoff");
    }

    @Override
    public void avancar(int centimetros) throws FalhaComunicacaoException {
        enviarComando("forward " + centimetros);
    }

    @Override
    public void girarDireita(int graus) throws FalhaComunicacaoException {
        enviarComando("cw " + graus);
    }

    @Override
    public void pousar() throws FalhaComunicacaoException {
        enviarComando("land");
    }
}
