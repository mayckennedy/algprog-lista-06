import java.util.Scanner;

public class Exercicio01vetores {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] v = new int [5];

        for (int i = 0; i < 5; i++){
            System.out.println("Digite um numero:");

            v [i]  = sc.nextInt();
        }
        System.out.println("Numeros digitados");

        for (int i = 0; i < 5; i++){
            System.out.println(v[i]);
        }
        sc.close();





    }
}