package basics;

import java.util.Scanner;

public class disarium_number {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
       

        int temp = n;
        int count = 0;
        int sum = 0;

        // Count digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = n;

        // Calculate sum of powers
        while (temp > 0) {
            int digit = temp % 10;

            int power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;

            count--;
            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println("Disarium Number");
        } else {
            System.out.println("Not Disarium Number");
        }
    }
}
