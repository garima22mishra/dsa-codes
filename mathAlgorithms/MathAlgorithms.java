package mathAlgorithms;

public class MathAlgorithms {

	public static int reverse(int A) {
		boolean sign = (A < 0) ? true : false;

		A = Math.abs(A);
		long rev = 0;

		while (A != 0) {
			rev = (rev * 10) + A % 10;
			A = A / 10;
		}

		if (rev > Integer.MAX_VALUE) {
			return 0;
		}

		if (sign) {
			return (int) -rev;
		}

		return (int) rev;
	}

	public static int isPalindrome(int A) {

		long rev = 0;
		int temp = Math.abs(A);
		A = Math.abs(A);

		while (temp > 0) {
			rev = (rev * 10) + (temp % 10);
			temp = temp / 10;
		}

		if (rev > Integer.MAX_VALUE) {
			return 0;
		}

		if (rev < Integer.MIN_VALUE) {
			return 0;
		}
		if (A == rev)
			return 1;

		return 0;
	}

	public static boolean isHappy(int n) {
		int sum = 0;
		if (n == 1 || sum == 1)
			return true;

		while (n != 0) {
			int x = n % 10;
			n = n / 10;
			sum += Math.pow(x, 2);
		}
		if (sum == 1) {
			return true;
		}
		n = sum;
		return isHappy(n);

	}

	public static void main(String[] args) {
		int reverse = MathAlgorithms.reverse(-1146467285);
		System.out.println(reverse);
		int palindrome = MathAlgorithms.isPalindrome(-2147447412);
		System.out.println(palindrome);
		boolean happy = MathAlgorithms.isHappy(19);
		System.out.println(happy);
	}
}
