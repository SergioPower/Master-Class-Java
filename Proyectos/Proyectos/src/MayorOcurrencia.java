public class MayorOcurrencia {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 3, 4, 5, 5, 5, 6, 7};


        int ganador = 0;
        int mayorOcurrencias = 0;
        for (int i = 0; i < numeros.length; i++) {
            int recurrencias = 0;
            for (int j = 0; j < numeros.length; j++) {
                if (numeros[i] == numeros[j]) {
                    recurrencias++;
                }
            }
            if (recurrencias > mayorOcurrencias) {
                mayorOcurrencias = recurrencias;
                ganador = numeros[i];
            }
        }
        System.out.println("La mayor ocurrencias es: " + mayorOcurrencias);
        System.out.println("El elemento que mas se repite es: " + ganador);

    }
}
