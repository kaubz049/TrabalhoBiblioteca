public class ErroEmprestimo {
    private String mensagem;
    private boolean temErro;

    public ErroEmprestimo() {
        this.mensagem = "";
        this.temErro = false;
    }

    public void setErro(String mensagem) {
        this.mensagem = mensagem;
        this.temErro = true;
    }

    public void limpar() {
        this.mensagem = "";
        this.temErro = false;
    }

    public boolean temErro() {
        return temErro;
    }

    public String getMensagem() {
        return mensagem;
    }
}