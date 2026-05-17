import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorJob {
    private ArrayList<Job> jobs = new ArrayList<>();

    public void cadastrar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- Cadastrar Job ---");
        System.out.print("Título do job: ");
        String titulo = sc.nextLine();
        System.out.print("Cliente: ");
        String cliente = sc.nextLine();
        System.out.print("Responsável pela arte: ");
        String arte = sc.nextLine();
        System.out.print("Responsável pela postagem: ");
        String postagem = sc.nextLine();
        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        jobs.add(new Job(titulo, cliente, arte, postagem, descricao));
        System.out.println("✔ Job cadastrado com sucesso!");
    }

    public void listar() {
        System.out.println("\n--- Lista de Jobs ---");
        if (jobs.isEmpty()) {
            System.out.println("Nenhum job cadastrado.");
            return;
        }
        for (int i = 0; i < jobs.size(); i++) {
            System.out.println((i + 1) + ". " + jobs.get(i));
        }
    }

    public void atualizarStatus() {
        Scanner sc = new Scanner(System.in);
        listar();
        if (jobs.isEmpty()) return;
        System.out.print("Número do job para atualizar: ");
        int num = sc.nextInt();
        sc.nextLine();
        if (num < 1 || num > jobs.size()) {
            System.out.println("Job inválido!");
            return;
        }
        System.out.println("Status: 1. Aberto  2. Em andamento  3. Aguardando aprovação  4. Concluído");
        System.out.print("Escolha: ");
        int s = sc.nextInt();
        sc.nextLine();
        String[] status = {"Aberto", "Em andamento", "Aguardando aprovação", "Concluído"};
        if (s >= 1 && s <= 4) {
            jobs.get(num - 1).setStatus(status[s - 1]);
            System.out.println("✔ Status atualizado!");
        }
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 4) {
            System.out.println("\n--- Gerenciar Jobs ---");
            System.out.println("1. Cadastrar job");
            System.out.println("2. Listar jobs");
            System.out.println("3. Atualizar status");
            System.out.println("4. Voltar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> atualizarStatus();
                case 4 -> System.out.println("Voltando...");
                default -> System.out.println("Opção inválida!");
            }
        }
    }
    public ArrayList<Job> getJobs() {
        return jobs;
    }
}