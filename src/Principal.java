import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Cadastrar Usuario");
            System.out.println("3 - Listar Livros");
            System.out.println("4 - Emprestar Livro");
            System.out.println("5 - Devolver Livro");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            // TRY CATCH 1 - trata entrada invalida no menu
            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido");
                continue;
            }

            if (opcao == 1) {
                // TRY CATCH 2 - trata erro ao cadastrar livro
                try {
                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine();
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    Livro livro = new Livro(codigo, titulo, autor);
                    biblioteca.adicionarLivro(livro);
                    System.out.println("Livro cadastrado");
                } catch (Exception e) {
                    System.out.println("Erro ao cadastrar livro");
                }

            } else if (opcao == 2) {
                System.out.print("Matricula: ");
                String matricula = sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                Usuario usuario = new Usuario(matricula, nome);
                biblioteca.adicionarUsuario(usuario);
                System.out.println("Usuario cadastrado");

            } else if (opcao == 3) {
                biblioteca.listarLivros();

            } else if (opcao == 4) {
                System.out.print("Codigo do livro: ");
                String codigo = sc.nextLine();

                ErroEmprestimo resultado = biblioteca.emprestarLivro(codigo);

                if (resultado.temErro()) {
                    System.out.println("Erro: " + resultado.getMensagem());
                } else {
                    System.out.println("Emprestimo realizado");
                }

            } else if (opcao == 5) {
                System.out.print("Codigo do livro: ");
                String codigo = sc.nextLine();

                // TRY CATCH 3 - trata erro na devolucao
                try {
                    ErroEmprestimo resultado = biblioteca.devolverLivro(codigo);

                    if (resultado.temErro()) {
                        System.out.println("Erro: " + resultado.getMensagem());
                    } else {
                        System.out.println("Devolucao realizada");
                    }
                } catch (Exception e) {
                    System.out.println("Erro na devolucao");
                }
            }
        }

        sc.close();
        System.out.println("Sistema encerrado");
    }
}