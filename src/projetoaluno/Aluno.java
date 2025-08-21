package projetoaluno;

public class Aluno {
    String nome;
    String matricula; 
    double notaAv1;
    double notaAv2;
    double media;

    void dados() {
        System.out.println("Nome aluno: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("1 avaliação: " + notaAv1);
        System.out.println("2 avaliação: " + notaAv2);
    }
    double calculoMedia() {
        media = (notaAv1 + notaAv2) / 2;
        System.out.println("O aluno possui média: " + media);
        return media;
    
    }
    void situacaoAluno() {
        if (media >= 7) {
            System.out.println("O aluno está aprovado com a média: " + media);
        }
        else if (media >= 4 ){
            System.out.println("O aluno está na prova final!" + media);
        }
        else {
            System.out.println("O aluno está reprovado!" + media);
        }
    }
}