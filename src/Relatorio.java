import java.util.ArrayList;

public class Relatorio {

    public static void gerarRelatorioJobs(ArrayList<Job> jobs) {
        System.out.println("\n===== RELATÓRIO DE JOBS =====");
        if (jobs.isEmpty()) {
            System.out.println("Nenhum job cadastrado.");
            return;
        }
        int abertos = 0, emAndamento = 0, aguardando = 0, concluidos = 0;
        for (Job j : jobs) {
            System.out.println("- " + j);
            switch (j.getStatus()) {
                case "Aberto" -> abertos++;
                case "Em andamento" -> emAndamento++;
                case "Aguardando aprovação" -> aguardando++;
                case "Concluído" -> concluidos++;
            }
        }
        System.out.println("\n--- Resumo ---");
        System.out.println("Total de jobs: " + jobs.size());
        System.out.println("Abertos: " + abertos);
        System.out.println("Em andamento: " + emAndamento);
        System.out.println("Aguardando aprovação: " + aguardando);
        System.out.println("Concluídos: " + concluidos);
        System.out.println("==============================");
    }

    public static void gerarRelatorioClientes(ArrayList<Cliente> clientes) {
        System.out.println("\n===== RELATÓRIO DE CLIENTES =====");
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println("- " + c);
        }
        System.out.println("Total de clientes: " + clientes.size());
        System.out.println("=================================");
    }
}