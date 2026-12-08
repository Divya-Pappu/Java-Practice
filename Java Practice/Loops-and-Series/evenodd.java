package basics;
import java.util.Scanner;
public class evenodd {
	static void checkevenodd(int n) {
		if((n & 1)==0) {
			System.out.println("even");
		}
		else {
			System.out.println("odd");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number: ");
		int n = sc.nextInt();
		checkevenodd(n);
		
	}

}
