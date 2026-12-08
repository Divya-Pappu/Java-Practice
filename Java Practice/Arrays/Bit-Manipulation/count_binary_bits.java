package basics;

import java.util.Scanner;

public class count_binary_bits {

    static int countBits(int n) {

        int count = 0;

        while (n > 0) {
            count = count + (n & 1);
            n = n >> 1;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");

        int n = sc.nextInt();

        System.out.println(countBits(n));
    }
}

