public class Usuario {
    private String nome;
    private String email;
    private String login;
    private String senha;
    private String cargo;

    public Usuario(String nome, String email, String login, String senha, String cargo) {
        this.nome = nome;
        this.email = email;
        this.login = login;
        this.senha = senha;
        this.cargo = cargo;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getLogin() { return login; }
    public String getSenha() { return senha; }
    public String getCargo() { return cargo; }

    public String toString() {
        return "Nome: " + nome + " | Email: " + email + " | Cargo: " + cargo;
    }
}