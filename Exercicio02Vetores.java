import java.util.Scanner;

public class Exercicio02Vetores {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int [] v = new int [10];

    for (int i = 0; i < 10; i++){
        System.out.println("Digite um numero");
        v [i] = sc.nextInt();
    }
    System.out.println("Orden inversa");

    for(int i = 9; i < 10; i--){
        System.out.println(v[i]);
    }
    sc.close();
   } 
}
