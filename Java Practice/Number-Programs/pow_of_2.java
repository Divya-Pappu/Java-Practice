package basics;
import java.util.Scanner;
public class pow_of_2 {
	static void checkpow2(int n) {
		if(n > 0 && (n & (n - 1))==0) {
			System.out.println("Power of 2");
		}
		else {
			System.out.println("Not a pow of 2");
		}
	}	
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number: ");
	int n = sc.nextInt();
	checkpow2(n);
}
}

