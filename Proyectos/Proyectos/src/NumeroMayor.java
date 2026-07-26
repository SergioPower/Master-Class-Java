import java.util.Scanner;

public class NumeroMayor {
    public static void main(String[] args) {
        //Pedir 2 números
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un número: ");
        int num1 = sc.nextInt();

        System.out.println("Ingrese otro número: ");
        int num2 = sc.nextInt();

        //Ordenar de mayor a menor y imprimir
        if(num1>num2){
            System.out.println(num1+" "+num2);
        } else {
            System.out.println(num2+" "+num1);
        }
    }
}
