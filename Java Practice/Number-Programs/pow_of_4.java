package basics;
import java.util.Scanner;

public class pow_of_4{

    static void checkPowerOfFour(int n) {

        if (n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0) {
            System.out.println("Power of 4");
        } else {
            System.out.println("Not a Power of 4");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");

        int n = sc.nextInt();

        checkPowerOfFour(n);
    }
}
