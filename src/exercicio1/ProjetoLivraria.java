package exercicio1;

public class ProjetoLivraria {

    public static void main(String[] args) {

        Livro l1 = new Livro();
        l1.titulo = "O Código da Vinci";
        l1.anoPublicacao = 2003;
        l1.valorLivro = 80.0;
        l1.cadastramento();
        l1.consulta();

        Livro l2 = new Livro();
        l2.titulo = "O Senhor dos Anéis";
        l2.anoPublicacao = 1954;
        l2.valorLivro = 150.0;
        l2.cadastramento();
        l2.consulta();
    }
}