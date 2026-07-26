package Temp;

public class regex {
	public static void main(String ar[]) {
		
		String str = "HelloWorld";
		
		String pattern = "^Helt.*" ;
		
		System.out.println(str.matches(pattern));
	}
}
