import java.util.Scanner;

public class Potencia {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("base: ");
        double base = sc.nextDouble();
        System.out.print("exp: ");
        int exp = sc.nextInt();

        double resultado = 1;
        for (int i = 0; i < exp; i++) {
            resultado *= base;
        }

        System.out.println(resultado);

        sc.close();
    }
}