package Junit;

public class JUnitTask9Code {
 public static void main(String ar[]) {
	 
	 String temp1 = new String("hello");
	 String temp2 = new String("hello");
	 String temp3 = "hello";
	 String temp4 = "hello";
	 
	 String temp5 = "" ;
	 String temp6 = "   ";
	 
	 System.out.println(temp5.isBlank());
	 System.out.println(temp5.isEmpty());
	 
	 System.out.println(temp6.isBlank());
	 System.out.println(temp6.isEmpty());
	 
	 System.out.println(temp1 == temp2);
	 System.out.println(temp2 == temp3);
	 System.out.println(temp3 == temp4);
	 System.out.println(temp4 == temp1);
	 
	 System.out.println("------------");
	 
	 System.out.println(temp1.equals(temp2));
	 System.out.println(temp2.equals(temp3));
	 System.out.println(temp3.equals(temp4));
	 System.out.println(temp4.equals(temp1));
 }
}