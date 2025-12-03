public class Livro {
    private String codigo;
    private String titulo;
    private String autor;
    private boolean emprestado;

    public Livro(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.emprestado = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public void setEmprestado(boolean emprestado) {
        this.emprestado = emprestado;
    }

    public String toString() {
        return codigo + " - " + titulo + " (" + autor + ") - " +
                (emprestado ? "Emprestado" : "Disponivel");
    }
}