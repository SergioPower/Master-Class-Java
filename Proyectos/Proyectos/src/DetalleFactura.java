import java.util.Scanner;

public class DetalleFactura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el nombre de la factura: ");
        String nombreFactura = scanner.nextLine();

        System.out.println("Ingrese el valor del primer producto: ");
        double precio1 = scanner.nextDouble();

        System.out.println("Ingrese el valor del segundo producto: ");
        double precio2 = scanner.nextDouble();

        int impuesto = 19;

        double totalBruto = precio1 + precio2;

        double montoImpuesto = totalBruto * 0.19;

        double totalNeto = totalBruto + montoImpuesto;

        System.out.println("La factura producto de "+nombreFactura+" tiene un total bruto de "+totalBruto+", con un impuesto de "+montoImpuesto+" y el monto después de impuesto es de "+totalNeto);

    }
}
