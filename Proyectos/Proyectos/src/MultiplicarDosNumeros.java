import java.util.Scanner;

public class MultiplicarDosNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int num1 = sc.nextInt();

        System.out.println("Digite otro numero: ");
        int num2 = sc.nextInt();

        int result = 0;

        boolean negativo = false;

        if (num1 < 0) {
            num1 = -num1;
            negativo = !negativo;
        }

        if (num2 < 0) {
            num2 = -num2;
            negativo = !negativo;
        }

        for (int i = 0; i < num1; i++) {
            result += num2;
        }

        if (negativo){
            result = -result;
        }
        System.out.println("result = " + result);
    }
}
