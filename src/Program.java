import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantos numeros vc vai digitar?");
        int num = sc.nextInt();
        int[] vet = new int[num];

        for (int i = 0; i < num; i++) {
            System.out.print("digite um numero:");
            vet[i] = sc.nextInt();
        }

        System.out.println("Numeros negativos:");
        for (int i = 0; i < num; i++) {
            if (vet[i] < 0) {
                System.out.println(vet[i]);
            }
        }

        sc.close();
    }
}
