import java.util.Scanner;

public class NumeroMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de números a comparar: ");
        int cantidad = sc.nextInt();

        if (cantidad < 10){
            System.out.println("Error: Debe comparar al menos 10 números enteros!");
        } else {
            int numeroMenor = Integer.MAX_VALUE;

            for (int i = 1; i <= 10; i++) {
                System.out.println("Valor " + i + ": ");
                int numero = sc.nextInt();
                if (numero < numeroMenor) {
                    numeroMenor = numero;
                }
            }
            if (numeroMenor < 10) {
                System.out.println("El número menor es menor que 10!");
            } else {
                System.out.println("El número menor es igual o mayor que 10!");
            }
        }

    }
}
