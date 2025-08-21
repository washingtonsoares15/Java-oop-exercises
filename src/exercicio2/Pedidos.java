package exercicio2;

public class Pedidos {

    public static void main(String[] args) {
        Livraria a1 = new Livraria ();

        a1.nome = "Akira";
        a1.codigoPedido = "45";
        a1.valorCompra = 129.0;

        a1.resumoCompra();
        a1.adicionarPedido(35.0);
        System.out.println("");
        a1.adicionarPedido(22.0);
        System.out.println("");
        a1.resumoCompra();
    }
}
