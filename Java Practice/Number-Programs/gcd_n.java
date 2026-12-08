package basics;

import java.util.Scanner;

public class gcd_n {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        // Read array elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int gcd = arr[0];

        // Find GCD of all numbers
        for (int i = 1; i < n; i++) {

            int a = gcd;
            int b = arr[i];

            while (b != 0) {
                int r = a % b;
                a = b;
                b = r;
            }

            gcd = a;
        }

        System.out.println("GCD = " + gcd);

        sc.close();
    }
}

