import java.util.Scanner;

public class Secante {

    static double f(double x) {
        return x * x - 4; // x^2 - 4
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double x0, x1, x2, tol;
        int max;

        System.out.print("x0: ");
        x0 = sc.nextDouble();

        System.out.print("x1: ");
        x1 = sc.nextDouble();

        System.out.print("Tolerancia: ");
        tol = sc.nextDouble();

        System.out.print("Max iteraciones: ");
        max = sc.nextInt();

        for (int i = 0; i < max; i++) {

            if (f(x1) - f(x0) == 0) {
                System.out.println("Division entre cero");
                return;
            }

            x2 = x1 - (f(x1) * (x1 - x0)) / (f(x1) - f(x0));

            if (Math.abs(x2 - x1) < tol) {
                System.out.println("Raiz aproximada: " + x2);
                return;
            }

            x0 = x1;
            x1 = x2;
        }

        System.out.println("No convergio");
    }
}