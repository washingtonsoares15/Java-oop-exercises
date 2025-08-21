package projetocarro;

public class Carro {
    String marcaVeiculo; 
    String modeloVeiculo;
    int anoVeiculo; 

    void dadosVeiculo() {
        System.out.println("Marca do veículo: " + marcaVeiculo);
        System.out.println("Modelo do veículo: " + modeloVeiculo);
        System.out.println("Ano do veículo: " + anoVeiculo);
    }
    void carroLigando() {
        System.out.println("O veículo está sendo ligado, aguarde!");
    }
    void alterarVeiculo(String novaMarca, String novoModelo, int novoAno) {
        marcaVeiculo = novaMarca;
        modeloVeiculo = novoModelo;
        anoVeiculo = novoAno;
    }
}
