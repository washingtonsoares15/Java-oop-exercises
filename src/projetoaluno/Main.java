package projetoaluno;

public class Main {

    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        a1.nome = "Daniel";
        a1.matricula = "04179";
        a1.notaAv1 = 9.0;
        a1.notaAv2 = 7.0; 

        a1.dados();
        a1.calculoMedia();
        a1.situacaoAluno();

    }
}
