package basics;

import java.util.Scanner;

public class tech_number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int count = 0;

        // Count digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        if (count % 2 == 0) {

            int divisor = 1;

            for (int i = 1; i <= count / 2; i++) {
                divisor = divisor * 10;
            }

            int first = n / divisor;
            int second = n % divisor;

            int sum = first + second;
            int square = sum * sum;

            if (square == n) {
                System.out.println("Tech Number");
            } else {
                System.out.println("Not a Tech Number");
            }

        } else {
            System.out.println("Not a Tech Number");
        }

        sc.close();
    }
}
