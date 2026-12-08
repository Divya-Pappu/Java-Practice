package basics;

public class fibonacci {
	public static void main(String[] args) {
		int a=0;
		int b = 1;
		int n = 5;
		for(int i = 0; i < n; i++) {
			int sum = a + b;
			System.out.println(a);
			a = b;
			b = sum;
		}
		}
	}

