public class ImprimirNumeroMasAlto {
    public static void main(String[] args) {

        int[] arreglo = {14, 33, 15, 36, 78, 21, 43};
        int numeroMayor = 0;

        for (int i = 0; i <= arreglo.length - 1; i++) {
            if (arreglo[i] > numeroMayor) {
                numeroMayor = arreglo[i];
            }
        }
        System.out.println(numeroMayor);
    }
}
