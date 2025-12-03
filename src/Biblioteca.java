import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ErroEmprestimo erro;

    public Biblioteca() {
        this.livros = new ArrayList<Livro>();
        this.usuarios = new ArrayList<Usuario>();
        this.erro = new ErroEmprestimo();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void listarLivros() {
        for (int i = 0; i < livros.size(); i++) {
            System.out.println(livros.get(i));
        }
    }

    public void listarUsuarios() {
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(usuarios.get(i));
        }
    }

    public Livro buscarLivro(String codigo) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getCodigo().equals(codigo)) {
                return livros.get(i);
            }
        }
        return null;
    }

    public ErroEmprestimo emprestarLivro(String codigo) {
        erro.limpar();
        Livro livro = buscarLivro(codigo);

        if (livro == null) {
            erro.setErro("Livro nao encontrado");
            return erro;
        }

        if (livro.isEmprestado()) {
            erro.setErro("Este livro ja esta emprestado");
            return erro;
        }

        livro.setEmprestado(true);
        return erro;
    }

    public ErroEmprestimo devolverLivro(String codigo) {
        erro.limpar();
        Livro livro = buscarLivro(codigo);

        if (livro == null) {
            erro.setErro("Livro nao encontrado");
            return erro;
        }

        livro.setEmprestado(false);
        return erro;
    }
}