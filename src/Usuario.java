public class Usuario {
    private String matricula;
    private String nome;

    public Usuario(String matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String toString() {
        return matricula + " - " + nome;
    }
}