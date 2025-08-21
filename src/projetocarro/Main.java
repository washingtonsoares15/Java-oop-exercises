package projetocarro;

public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        c1.marcaVeiculo = "Toyota";
        c1.modeloVeiculo = "Camry";
        c1.anoVeiculo = 2020;
        c1.dadosVeiculo();
        c1.carroLigando();

        System.out.println("-----------------------------------------");

        Carro c2 = new Carro();
        c2.marcaVeiculo = "Chevrolet";
        c2.modeloVeiculo = "Camaro";
        c2.anoVeiculo = 2025;
        c2.dadosVeiculo();
        c2.carroLigando();

        System.out.println("-------------------------------------------");

        c2.alterarVeiculo("Fiat", "Uno", 2009);
        c2.dadosVeiculo();
        
    }
}