import java.util.Scanner;

public class Primero {
    public static void main(String[] args) {
        int num1, num2, R;

        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese primer número: ");
        num1=teclado.nextInt();

        System.out.println("Ingrese segundo número: ");
        num2 = teclado.nextInt();

        R = num1 + num2;
        System.out.println("Resultado: " + R);
    }
}
