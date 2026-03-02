import java.util.Scanner;

public class Factoriel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez un entier positif : ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Erreur : le nombre doit être positif.");
        } else {
            long factoriel = calculerFactoriel(n);
            System.out.println(n + "! = " + factoriel);
        }

        scanner.close();
    }

    public static long calculerFactoriel(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}