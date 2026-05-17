import java.util.Scanner;

// Classe principal do sistema CreativeFlow
// Gerencia o menu principal e chama os módulos do sistema
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        GerenciadorCliente gerenciadorCliente = new GerenciadorCliente();
        GerenciadorJob gerenciadorJob = new GerenciadorJob();
        int opcao = 0;

        // Loop principal do sistema
        while (opcao != 5) {
            System.out.println("\n=== CreativeFlow - Sistema de Gestão ===");
            System.out.println("1. Gerenciar Usuários");
            System.out.println("2. Gerenciar Clientes");
            System.out.println("3. Gerenciar Jobs");
            System.out.println("4. Relatórios");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> gerenciadorUsuario.menu();
                case 2 -> gerenciadorCliente.menu();
                case 3 -> gerenciadorJob.menu();
                case 4 -> {
                    Scanner sc = new Scanner(System.in);
                    System.out.println("\n--- Relatórios ---");
                    System.out.println("1. Relatório de Jobs");
                    System.out.println("2. Relatório de Clientes");
                    System.out.print("Opção: ");
                    int r = sc.nextInt();
                    switch (r) {
                        case 1 -> Relatorio.gerarRelatorioJobs(gerenciadorJob.getJobs());
                        case 2 -> Relatorio.gerarRelatorioClientes(gerenciadorCliente.getClientes());
                        default -> System.out.println("Opção inválida!");
                    }
                }
                case 5 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}