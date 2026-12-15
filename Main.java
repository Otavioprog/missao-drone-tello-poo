package dronepoo2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ler comprimento e largura via scanner
        System.out.println("informe o comprimento (20 a 500cm):" );
        int comprimento=scanner.nextInt();

        System.out.println("infome a largura (20 a 500 cm):");
        int largura=scanner.nextInt();
        scanner.nextLine();
        // Instancia a Missao(comprimento, largura) e capturar ParametroInvalidoException se inválido
        Missao missao;
        try{
           missao=new Missao(comprimento, largura);   
        }catch (ParametroInvalidoException e) {
            System.out.println("Erro nos Parametros da missao:" + e.getMessage());
            scanner.close();
            return;
        }
        // Exibi o plano de voo gerado para conferência
        System.out.println("\\n--- Plano de Voo ---");
        for (AcaoDeVoo acao : missao.getPlanoDeVoo()){
            System.out.println("-" + acao.getDescricao());
        }
        // Pergunta ao usuário se usará (1) DroneSimulado ou (2) DroneTello Real
        System.out.println("\n Escolha o modo (1) DroneSimulado ou o (2) DroneTello Real ");
        String opcao = scanner.nextLine().trim();
        // Se simulado, parametrizar bateria inicial e índice para teste de falha
        Drone droneEscolhido;
        if("2".equals(opcao)){
            droneEscolhido = new DroneTello();

            }else{
            System.out.println("Bateria inicial (0 a 100):");
            int bateriaInicial = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Falhar em qual avanço? (0 para não falhar):");
            int avancoParaFalhar = scanner.nextInt();
            scanner.nextLine();

            droneEscolhido = new  DroneSimulado(bateriaInicial,avancoParaFalhar);
        }
        // Solicita confirmação final do operador (S/N) antes da decolagem
           System.out.println("\nConfirmar Decolagem ? (S/N):");
           String confirmacao = scanner.nextLine().trim();
           if(!confirmacao.equalsIgnoreCase("S")){
           System.out.println("Missao Cancelada Pelo Operador.");
           scanner.close();
           return;
           }
        // Invoca missao.executar(droneEscolhido)
           missao.executar(droneEscolhido);
           scanner.close();
    }
}
