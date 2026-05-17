import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorCliente {
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void cadastrar() {
        System.out.println("\n--- Cadastrar Cliente ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Contrato: ");
        String contrato = scanner.nextLine();

        clientes.add(new Cliente(nome, email, telefone, contrato));
        System.out.println("✔ Cliente cadastrado com sucesso!");
    }

    public void listar() {
        System.out.println("\n--- Lista de Clientes ---");
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i));
        }
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 3) {
            System.out.println("\n--- Gerenciar Clientes ---");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Voltar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}