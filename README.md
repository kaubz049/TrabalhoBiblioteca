sistema de biblioteca básico onde dá pra cadastrar livros e usuários, emprestar e devolver livros. Tem as classes Livro e Usuario que guardam os dados, a Biblioteca que faz as operações, e a ErroEmprestimo que guarda as mensagens de erro.



try/catch em 3 lugares: um no menu pra quando o usuário digita letra ao invés de número, outro no cadastro de livro pra evitar erros, e o último na devolução. A classe ErroEmprestimo funciona tipo uma exceção mas é só uma classe normal que avisa quando tem erro, tipo quando tenta emprestar um livro que já tá emprestado.