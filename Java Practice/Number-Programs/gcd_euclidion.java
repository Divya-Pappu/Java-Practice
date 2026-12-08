package basics;

public class gcd_euclidion {
    public static void main(String[] args) {

        int a = 6;
        int b = 12;
        int r;

        while (b != 0) {
            r = a % b;
            a = b;
            b = r;
        }
 
        System.out.println("GCD = " + a);
    }

	}

