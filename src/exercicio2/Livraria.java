package exercicio2;

public class Livraria {
    String nome;
    String codigoPedido; 
    double valorCompra;

    void resumoCompra () {
        System.out.println("Nome do Cliente: " + nome);
        System.out.println("Código do Pedido: " + codigoPedido);
        System.out.printf("Valor total das compras: R$ %.2f \n", valorCompra);
    }
    double adicionarPedido (double valor) {
        valorCompra += valor;
        System.out.printf("Valor atualizado do pedido: R$ %.2f", valorCompra);
        return valorCompra;
    }
}
