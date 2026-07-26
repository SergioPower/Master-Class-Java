import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CalcularEdad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Ingresa tu fecha de nacimiento(\"dd/MM/yyyy\"): ");
        try {
            Date fechaNacimiento = formato.parse(sc.next());
            Date fechaActual = new Date();
            int añoCumplido = 1;
            if (fechaActual.getMonth() > fechaNacimiento.getMonth() ) {
                añoCumplido = 0;
            }
            int edad = fechaActual.getYear() - fechaNacimiento.getYear() - añoCumplido;
            System.out.println("edad = " + edad);

        } catch (ParseException e) {
            System.err.println("Formato incorrecto");
        }
    }
}
