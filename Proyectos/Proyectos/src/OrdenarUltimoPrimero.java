import java.util.Arrays;
import java.util.Scanner;

public class OrdenarUltimoPrimero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];

        System.out.println("Digite 10 numeros: ");
        for (int i = 0; i < numeros.length ; i++) {
            numeros[i] = sc.nextInt();
        }

        Arrays.sort(numeros);

        for (int i = 0; i < numeros.length / 2; i++) {
            System.out.println(numeros[i]);
            System.out.println(numeros[numeros.length - i - 1]);
        }
    }
}
