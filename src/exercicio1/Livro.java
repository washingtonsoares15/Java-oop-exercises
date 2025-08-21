package exercicio1;

public class Livro {
    String titulo;
    int anoPublicacao;
    double valorLivro;

    void cadastramento() {
        System.out.println("Livro sendo cadastrado, aguarde uns instantes.");
    }
    void consulta() {
        System.out.println("Título: " + titulo);
        System.out.println("Ano de Publicação: " + anoPublicacao);
        System.out.println("Valor do Livro: " + valorLivro);
    }
}