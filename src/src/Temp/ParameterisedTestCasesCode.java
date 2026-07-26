package Temp;

public class ParameterisedTestCasesCode {
	public static boolean isPalindrome(String toCheck) {
		for(int i = 0; i<toCheck.length() ;i++) {
			if(toCheck.charAt(i) != toCheck.charAt(toCheck.length()-i-1)) {
				return false;
			}
			if(i >= toCheck.length()-i-1) break;
		}
		return true ;
	}
}
