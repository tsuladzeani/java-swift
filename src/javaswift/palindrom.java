package javaswift;

public class palindrom {
	public static String canBePalindrome(String s) {
		int leftChar = 0, rightChar = s.length() - 1;

		while (leftChar < rightChar) {
			if (s.charAt(leftChar) != s.charAt(rightChar)) {
				if (isPalindrome(s, leftChar + 1, rightChar) || isPalindrome(s, leftChar, rightChar - 1)) {
					return "YES";
				} else {
					return "NO";
				}
			}
			leftChar++;
			rightChar--;
		}
		return "YES";
	}

	private static boolean isPalindrome(String s, int leftChar, int rightChar) {
		while (leftChar < rightChar) {
			if (s.charAt(leftChar) != s.charAt(rightChar)) {
				return false;
			}
			leftChar++;
			rightChar--;
		}
		return true;
	}

	public static void main(String[] args) {
		System.out.println(canBePalindrome("aabbaa"));
		System.out.println(canBePalindrome("abc"));
		System.out.println(canBePalindrome("abca"));
		System.out.println(canBePalindrome("aba"));
	}


}