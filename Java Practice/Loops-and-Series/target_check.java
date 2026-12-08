package basics;

public class target_check {
	public static void main(String[] args) {
		int a=0;
		int b = 1;
		int target = 8;
		boolean found = false;
		while(a <= target) {
			
			if(a == target) {
				found = true;
			}
			int sum = a + b;
			a = b;
			b = sum;
		}
		if(found) {
			System.out.print("Present");
		}
		else {
			System.out.print("Not Present");
		}
	}
}
