import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorUsuario {
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void cadastrar() {
        System.out.println("\n--- Cadastrar Usuário ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        System.out.println("Cargo (Diretor/Atendimento/Marketing/Criacao/ArteFinal/Producao/Midias/Financeiro): ");
        String cargo = scanner.nextLine();

        usuarios.add(new Usuario(nome, email, login, senha, cargo));
        System.out.println("✔ Usuário cadastrado com sucesso!");
    }

    public void listar() {
        System.out.println("\n--- Lista de Usuários ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + ". " + usuarios.get(i));
        }
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 3) {
            System.out.println("\n--- Gerenciar Usuários ---");
            System.out.println("1. Cadastrar usuário");
            System.out.println("2. Listar usuários");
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