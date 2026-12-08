package basics;

public class Lcm {
    public static void main(String[] args) {

        int a = 6;
        int b = 12;

        int x = a;
        int y = b;
        int r;

        while (y != 0) {
            r = x % y;
            x = y;
            y = r;
        }

        int gcd = x;
        int lcm = (a * b) / gcd;

        System.out.println("LCM = " + lcm);
    }
}

