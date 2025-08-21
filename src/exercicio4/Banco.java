package exercicio4;

public class Banco {
    
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Francisco Souza"; 
        conta1.numeroBancario = "19847";
        conta1.saldo = 3000;
        conta1.consultarSaldo();
        conta1.depositar(1000.0); 
        conta1.sacar(2000.0);

        System.out.println("");

        ContaBancaria conta2 = new ContaBancaria();
        conta2.titular = "Francisca Maria"; 
        conta2.numeroBancario = "13589";
        conta2.saldo = 200;
        conta2.consultarSaldo();
        conta2.depositar(400.0);
        conta2.sacar(900.0);
    }
}
