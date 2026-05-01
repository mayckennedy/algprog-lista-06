import java.util.Scanner;

public class Exercicio07VetorOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int soma = 0;
        int produto = 1;

        for(int i = 0; i< 5;i++){
            System.out.println("Digite o" + (i + 1) + "numero:");
            numeros[i] = sc.nextInt();
            soma += numeros[i];
            produto *= numeros[i]
        }
        System.out.println("\nSoma:" + soma);
        System.out.println("Produto" + produto);

        sc.close();
    }
}
