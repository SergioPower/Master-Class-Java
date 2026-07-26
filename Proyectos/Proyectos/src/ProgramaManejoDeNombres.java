public class ProgramaManejoDeNombres {
    public static void main(String[] args) {
        String nom1 = args[0];
        String nom2 = args[1];
        String nom3 = args[2];

        String nuevoNom1 = nom1.substring(1,2).toUpperCase().concat(".").concat(nom1.substring(nom1.length()-2));
        String nuevoNom2 = nom2.substring(1,2).toUpperCase().concat(".").concat(nom2.substring(nom2.length()-2));
        String nuevoNom3 = nom3.substring(1,2).toUpperCase().concat(".").concat(nom3.substring(nom3.length()-2));

        String Result = nuevoNom1.concat("_").concat(nuevoNom2).concat("_").concat(nuevoNom3);

        System.out.println("nuevoNom1 = " + nuevoNom1);
        System.out.println("nuevoNom2 = " + nuevoNom2);
        System.out.println("nuevoNom3 = " + nuevoNom3);
        System.out.println("Result = " + Result);
    }
}
