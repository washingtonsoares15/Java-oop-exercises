package exercicio4;

public class ContaBancaria {
    String titular;
    String numeroBancario; 
    double saldo;

    double depositar(double valor) {
        if (valor >= 0) {
            saldo += valor;
            System.out.printf("Seu depósito %.2f foi realizado com sucesso \n", valor);
        }
        else {
            System.out.println("Depósito não realizado. Veerifique seus  dados e o valor!");
        } 
        return saldo;
    }
    double sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("Seu saque %.2f foi realizado com sucesso. Seu saldo atual é: R$ %.2f \n", valor, saldo );
        } 
        else {
            System.out.println("Saque não realizado!! Saldo insuficiente. ");
        }
        return saldo;
    }
    void consultarSaldo() {
        System.out.printf("Saldo atual da conta é de: R$ %.2f %n", saldo);
    }
}