package basics;

import java.util.Scanner;

public class geometric_pregression {

    static int sumGP(int a, int r, int n) {

        int sum = 0;

        for (int i = 1; i <= n; i++) {

            sum = sum + a;

            a = a * r;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
System.out.println("Enter first term: ");
        int a = sc.nextInt();
        System.out.println("Enter Common ratio: ");
        int r = sc.nextInt();
        System.out.println("Enter no.of term: ");
        int n = sc.nextInt();

        int result = sumGP(a, r, n);

        System.out.println("Sum of GP = " + result);

        sc.close();
    }
}

