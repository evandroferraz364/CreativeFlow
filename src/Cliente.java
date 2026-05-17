public class Cliente {
    private String nome;
    private String email;
    private String telefone;
    private String contrato;

    public Cliente(String nome, String email, String telefone, String contrato) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.contrato = contrato;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getContrato() { return contrato; }

    public String toString() {
        return "Cliente: " + nome + " | Email: " + email + " | Telefone: " + telefone + " | Contrato: " + contrato;
    }
}