package basics;

import java.util.Scanner;

public class harmonic_series {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        double sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + (1.0 / i);
        }

        System.out.println("Harmonic sum = " + sum);

        sc.close();
    }
}

