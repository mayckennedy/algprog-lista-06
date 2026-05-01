import java.util.Scanner;

public class Exercicio06Media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double [] media = new double[10];
        int aprovado = 0;

        for(int i = 0; i < 10; i++){
            double soma = 0;

            System.out.println("Aluno" + (i + 1));

            for( int j = 0; j < 4; j++){
                System.out.println("nota:");
                soma += sc.nextDouble();
            }
            media[i] = soma/4;

            if(media[i] >= 7 ){
               aprovado++;

        }}
        System.out.println("\nmedia dos alunos:");
        for(int i = 0; i < 10; i++){
            System.out.println("Aluno" + (i + 1) + ":" + aprovado);
        }

        System.out.println("\nQuantidade de alunos com média >= 7:" + aprovado);
        sc.close();
    }
}
