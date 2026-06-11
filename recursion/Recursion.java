package recursion;

public class Recursion {

	public static int power(int a, int b) {
		if(b == 0)
			return 1;
		return a * power(a, b-1);
	}
	
	public static int sum(int n) {
		if(n == 1)
			return 1;
		return n + sum(n-1);
	}
	
	public static void main(String[] args) {
		int power = power(3,4);
		System.out.println("3 power 4 is: "+power);
		
		int sum = sum(4);
		System.out.println("Sum of first 4 natural numbers is: "+ sum);

	}

}
