import javax.swing.*;

public class NombreMasLargoDeTresPersonas {
    public static void main(String[] args) {

        JOptionPane.showMessageDialog(null,"A continuación ingres los nombres completos completos (nombre + apellidos) de 3 integrantes de la familia o amigos");

        String persona1 = JOptionPane.showInputDialog("Ingresa nombre completo de la persona 1:");
        String persona2 = JOptionPane.showInputDialog("Ingresa nombre completo de la persona 2:");
        String persona3 = JOptionPane.showInputDialog("Ingresa nombre completo de la persona 3:");

        String[] nombrePersona1 = persona1.split(" ");
        String[] nombrePersona2 = persona2.split(" ");
        String[] nombrePersona3 = persona3.split(" ");

        String[] nombreMasLargo = nombrePersona1[0].length() > nombrePersona2[0].length() ? nombrePersona1 : nombrePersona2 ;
        nombreMasLargo = nombreMasLargo[0].length() > nombrePersona3[0].length() ? nombreMasLargo : nombrePersona3;

        String mensaje = nombreMasLargo[0] + " "+ nombreMasLargo[1] + " tiene el nombre más largo.";

        System.out.println(mensaje);
    }
}
