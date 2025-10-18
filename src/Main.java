import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Ingresa el primer número: ");
        int num1 = scanner.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int num2 = scanner.nextInt();

        System.out.print("Ingresa el tercer número: ");
        int num3 = scanner.nextInt();


        int mayor = Math.max(num1, Math.max(num2, num3));


        System.out.println("El número mayor es: " + mayor);


        if (num1 == num2 && num2 == num3) {
            System.out.println("Los tres números son iguales.");
        } else if (num1 == num2 || num1 == num3 || num2 == num3) {
            System.out.println("Hay al menos dos números iguales.");
        } else {
            System.out.println("Todos los números son diferentes.");
        }

        scanner.close();
    }
}
