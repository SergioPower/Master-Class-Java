import java.util.Scanner;

public class NotasAlumnos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite las notas del alumno");

        double[] notas = new double[20];
        double[] notasMayor5 = new double[20];
        double[] notasMenor4 = new double[20];
        double[] notas1 = new double[20];

        for (int i = 1; i <= 20; i++) {
            System.out.println("Nota " + i + ":");
            notas[i -1] = sc.nextDouble();
            if (notas[i] <= 0) {
                System.err.println("error finalizando el programa");
                System.exit(0);
            }
            if (notas[i -1] > 5){
                notasMayor5[i - 1] = notas[i -1];
            }
            if (notas[i -1] > 4){
                notasMenor4[i - 1] = notas[i -1];
            }
            if (notas[i -1] == 1){
                notas1[i - 1] = notas[i -1];
            }
        }

        // Promedio mayor a 5
        double promedioMayor5 = 0.0;
        int cantidad = 0;
        for (int i = 0; i <= notasMayor5.length -1; i++) {

            if (notasMayor5[i] > 0.0) {
                cantidad++;
            }
            promedioMayor5 += notasMayor5[i];
        }
        promedioMayor5 = promedioMayor5 / cantidad;
        System.out.printf("Promedio de Notas Mayor a 5.0 == %.2f\n", promedioMayor5);

        // Promedio menor a 4
        double promedioMenor4 = 0.0;
        cantidad = 0;
        for (int i = 0; i <= notasMenor4.length -1; i++) {

            if (notasMenor4[i] > 0.0) {
                cantidad++;
            }
            promedioMenor4 += notasMenor4[i];
        }
        promedioMenor4 = promedioMenor4 / cantidad;
        System.out.printf("Promedio de Notas Menor a 4.0 = %.2f\n", promedioMenor4);

        //Notas igual a 1
        int cantidadNotas1 = 0;
        for (int i = 0; i <= notas1.length -1; i++) {
            if (notas1[i] > 0.0) {
                cantidadNotas1++;
            }
        }
        System.out.println("Cantidad de Notas 1.0 = " + cantidadNotas1);

        //Promedio total
        double promedioTotal = 0.0;
        int suma = 0;
        for (int i = 0; i <= notas.length -1; i++) {
            suma += notas[i];
        }
        promedioTotal = suma / notas.length;
        System.out.println("Promedio de Notas Total = " + promedioTotal);


    }
}
