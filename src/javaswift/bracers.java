package javaswift;

public class bracers {
	public static void printAll(int n) {
		StringBuilder current = new StringBuilder();
		generateBraces(n, 0, 0, current);
	}

	private static void generateBraces(int n, int open, int close, StringBuilder current) {
		if (current.length() == 2 * n) {
			System.out.println(current.toString());
			return;
		}
		if (open < n) {
			current.append('{');
			generateBraces(n, open + 1, close, current);
			current.deleteCharAt(current.length() - 1);
		}
		if (close < open) {
			current.append('}');
			generateBraces(n, open, close + 1, current);
			current.deleteCharAt(current.length() - 1);
		}
	}

	public static void main(String[] args) {
		int n = 2;
		printAll(n);
	}
}
