package basics;

import java.util.Scanner;

public class deficient_number{

    static boolean isDeficient(int n) {

        int sum = 0;

        for (int i = 1; i < n; i++) {

            if (n % i == 0) {
                sum = sum + i;
            }
        }

        return sum < n;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0 && isDeficient(n)) {
            System.out.println("Deficient Number");
        } else {
            System.out.println("Not Deficient Number");
        }
    }
}

