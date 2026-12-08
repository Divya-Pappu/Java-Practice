package basics;

import java.util.Scanner;

public class combination {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter r: ");
        int r = sc.nextInt();

        int fact1 = 1;
        int fact2 = 1;
        int fact3 = 1;

        // Calculate n!
        for (int i = 1; i <= n; i++) {
            fact1 = fact1 * i;
        }

        // Calculate r!
        for (int i = 1; i <= r; i++) {
            fact2 = fact2 * i;
        }

        // Calculate (n-r)!
        for (int i = 1; i <= n-r; i++) {
            fact3 = fact3 * i;
        }

        int combination = fact1 / (fact2 * fact3);

        System.out.println("Combination = " + combination);

        sc.close();
    }
}

