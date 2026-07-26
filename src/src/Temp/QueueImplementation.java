package Temp;
import java.util.Queue;
import java.util.LinkedList;
public class QueueImplementation {
	public static void main(String ar[]) {
		Queue<Integer> Q1 = new LinkedList<>();
		
		Q1.add(10);
		Q1.add(20);
		Q1.add(30);
		Q1.add(40);
		
		System.out.println(Q1.peek);
	}
}
