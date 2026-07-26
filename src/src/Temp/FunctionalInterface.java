package Temp;

//import java.util.function.*;
//import java.util.Scanner;

public class FunctionalInterface {
	interface Greeter { String greet(String name); }
	public static void main(String[] args) {
		
//		Scanner sc = new Scanner(System.in);
		Greeter g = name -> "Hello, " + name + "!";
		System.out.println(g.greet("World"));
		
		
//		Predicate<Integer> isEven = n -> n % 2 == 0;
//		System.out.println("4 is even: " + isEven.test(4));
//		
//		Function<String, Integer> length = String::length;
//		System.out.println("Length: " + length.apply(sc.next()));
//		
//		Supplier<String> supplier = () -> "Supplied Value";
//		System.out.println(supplier.get());
 
		
 }
}
