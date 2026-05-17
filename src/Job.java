public class Job {
    private String titulo;
    private String cliente;
    private String responsavelArte;
    private String responsavelPostagem;
    private String status;
    private String descricao;

    public Job(String titulo, String cliente, String responsavelArte, String responsavelPostagem, String descricao) {
        this.titulo = titulo;
        this.cliente = cliente;
        this.responsavelArte = responsavelArte;
        this.responsavelPostagem = responsavelPostagem;
        this.descricao = descricao;
        this.status = "Aberto";
    }

    public String getTitulo() { return titulo; }
    public String getCliente() { return cliente; }
    public String getResponsavelArte() { return responsavelArte; }
    public String getResponsavelPostagem() { return responsavelPostagem; }
    public String getStatus() { return status; }
    public String getDescricao() { return descricao; }
    public void setStatus(String status) { this.status = status; }

    public String toString() {
        return "Job: " + titulo + " | Cliente: " + cliente +
                " | Arte: " + responsavelArte +
                " | Postagem: " + responsavelPostagem +
                " | Status: " + status;
    }
}