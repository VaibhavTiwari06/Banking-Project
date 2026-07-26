package Temp;
interface GenericTask<E>{
	public void process(E k , E l) ;
}
public class lambdaFunction {
	public static void main(String ar[]) {
		GenericTask<Integer> add = (Integer l , Integer m) -> System.out.println(l + m); 
		GenericTask<String> concat = (String l , String m) -> System.out.println(l + m); 
		GenericTask<Integer> multiply = (Integer l , Integer m) -> System.out.println(l * m); 
		add.process(20, 30);
		multiply.process(20, 30);
		concat.process("Raj","Riya");
	}
}
abstract class temp{
	public abstract void add(int num1 , int num2);
}

