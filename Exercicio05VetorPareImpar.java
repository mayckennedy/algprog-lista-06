import java.util.Scanner;

public class Exercicio05VetorPareImpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] v = new int[20];
        int [] par = new int[20];
        int [] impar = new int[20];

        int p = 0, im = 0;

        for( int i = 0; i< 20; i++){
            System.out.println("Digite um numero:");
            v [i] = sc.nextInt();
            
            if(v[i] % 2 == 0){
                par [p++] = v[i];
            }
            else{
                impar [im++] = v[i];
            }
            
        }

        System.out.println("Vetores originais:" );
        for(int i = 0; i < 20; i++)
            System.out.println(v[i] + "");
        
        System.out.println("\nVetores par");
        for (int i = 0; i < p; i++) System.out.print(par[i] + " ");

        System.out.println("\nÍmpares:");
        for (int i = 0; i < im; i++) System.out.print(impar[i] + " ");

        sc.close();
    }
}
