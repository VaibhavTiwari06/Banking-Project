package Temp;
import java.util.ArrayList;
import java.util.List;
interface Math{
	public int compute(int a,int b);
	default int process(int a , int b){
		return a;
	}
}
public class LambdaCalculator {
	public static void main(String ar[]) {
//		Math addition  = (int a , int b) ->  a + b ;
//		Math modulo	= (int a, int b) -> a % b ;
//		Math subtraction = (int a , int b) -> a - b ;
//		Math division = (int a , int b) -> a / b ;
//		Math multiplication = (int a , int b) -> a * b ;
//		addition.process(2, 3);
//		
		
		List<String> li = new ArrayList<String>();
		li.add("Raj");
		li.add("Sita");
		
		List<String> ans = new ArrayList<String>();
		
		li.forEach(x ->{if(x.matches("^S.*")) ans.add(x);} );
		
		for(String i :  ans) {
			System.out.println(i);
		}
	}
}
