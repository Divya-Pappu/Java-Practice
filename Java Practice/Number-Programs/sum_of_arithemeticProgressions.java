package basics;

import java.util.Scanner;

public class sum_of_arithemeticProgressions {

    static int sumAP(int a, int d, int n) {

        int sum = 0;

        for (int i = 1; i <= n; i++) {

            sum = sum + a;
            a = a + d;

        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number : ");

        int a = sc.nextInt();
        System.out.println("Enter common difference : ");
        int d = sc.nextInt();
        System.out.println("Enter number of terms : ");
        int n = sc.nextInt();

        int result = sumAP(a, d, n);

        System.out.println("Sum of AP = " + result);

        sc.close();
    }
}
