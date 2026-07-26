import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class MenuInteractivo {
    public static void main(String[] args) {
        int opcionIndice = 0;

        Map<String, Integer> opciones = new HashMap();
        opciones.put("Actualizar", 1);
        opciones.put("Eliminar", 2);
        opciones.put("Agregar", 3);
        opciones.put("Listar", 4);
        opciones.put("Salir", 5);

        do {
            Object[] opArreglo = opciones.keySet().toArray();

            Object opcion = JOptionPane.showInputDialog(null,
                    "Seleccione un Opción",
                    "Mantenedor de Productos",
                    JOptionPane.INFORMATION_MESSAGE, null, opArreglo, opArreglo[0]);
            if (opcion == null) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar una operación");
            } else {
                opcionIndice = opciones.get(opcion.toString());
                switch (opcion.toString()) {
                    case "Actualizar":
                        JOptionPane.showMessageDialog(null, "Usuario actualizado correctamente");
                        break;
                    case "Eliminar":
                        JOptionPane.showMessageDialog(null, "Usuario eliminado correctamente");
                        break;
                    case "Agregar":
                        JOptionPane.showMessageDialog(null, "Usuario agregado correctamente");
                        break;
                    case "Listar":
                        JOptionPane.showMessageDialog(null, "Lista de usuarios enviada correctamente");
                        break;
                    case "Salir":
                        JOptionPane.showMessageDialog(null, "Haz salido con exito!");
                        break;
                }
            }
        } while (opcionIndice != 5);




    }
}
