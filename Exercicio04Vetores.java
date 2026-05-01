import java.util.Scanner;

public class Exercicio04Vetores {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        char [] v = new char[10];
        int cont = 0;

        for(int i = 0; i < 10; i++){
            System.out.println("Digite um caractere");
            v[i] = sc.next().charAt(0);

            if ("aeiouAEIOU".indexOf(v[i])== -1){
                cont++;
            }

      }

      System.out.println("\nQuantidades" + cont);

      sc.close();

    }
}
