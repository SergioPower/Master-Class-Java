import java.util.Scanner;

public class ImprimirHistograma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[12];
        int[] contadores = new int[6];

        System.out.println("Introduce 12 números rango 1 al 6: ");

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = sc.nextInt();
            int numActual = numeros[i];
            contadores[numActual -1]++;
            if (numeros[i] < 1 && numeros[i] > 6) {
                System.err.println("Numero incorrecto. Debe ser un rango de 1 al 6");
                System.exit(1);
            }
        }

        for (int i = 0; i < contadores.length; i++) {
            System.out.print(i+1 + ": ");
            for (int j = 0; j < contadores[i]; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
