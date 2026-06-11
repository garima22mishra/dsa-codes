package easy.questions;

import java.util.Stack;

public class StackOperations {

	public static boolean isBalancedParenthese(String str) {
		if (str == null || str.isEmpty())
			return false;

		int l = str.length();

		Stack<Character> stack = new Stack<>();

		for (int i = 0; i < l; i++) {
			char ch = str.charAt(i);

			if (ch == '{' || ch == '[' || ch == '(') {
				stack.push(Character.valueOf(ch));
			} else if (ch == '}' || ch == ']' || ch == ')') {

				if (stack.isEmpty())
					return false;

				Character top = stack.pop();

				if ((ch == ']' && top != '[') || (ch == '}' && top != '{') || (ch == ')' && top != '('))
					return false;
			}
		}

		return stack.isEmpty();
	}

	public static void main(String[] args) {
		boolean balancedParenthese = StackOperations.isBalancedParenthese("([(({})");
		System.out.println(balancedParenthese);
	}

}
