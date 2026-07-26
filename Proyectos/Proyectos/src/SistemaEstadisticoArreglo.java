import java.util.Scanner;

public class SistemaEstadisticoArreglo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[7];

        System.out.println("Digita 7 numeros: ");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = sc.nextInt();
        }

        int contadorPositivos = 0;
        int contadorNegativos = 0;
        int contadorCeros = 0;
        double sumaNegativos = 0.0;
        double sumaPositivos = 0.0;
        double promedioPositivos = 0.0;
        double promedioNegativos = 0.0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0 && numeros[i] > 0) {
                sumaPositivos += numeros[i];
                contadorPositivos++;
            }
            if(numeros[i] < 0){
                sumaNegativos += numeros[i];
                contadorNegativos++;
            }
            if (numeros[i] == 0) contadorCeros++;
        }
        if (contadorPositivos > 0 ){
            promedioPositivos = sumaPositivos / contadorPositivos;
        }
        if (contadorNegativos > 0 ){
            promedioNegativos = sumaNegativos / contadorNegativos;
        }
        System.out.println("Promedio Positivos = " + promedioPositivos);
        System.out.println("Promedio Negativos = " + promedioNegativos);
        System.out.println("Contador Ceros = " + contadorCeros);
    }
}
