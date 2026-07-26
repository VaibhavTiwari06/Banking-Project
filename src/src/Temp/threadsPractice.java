package Temp;

class Mythread extends Thread {
	@Override
	public void run() {
		System.out.println("This is my thread code");
		for(int i =0 ;i<1000;i++) {
			System.out.println("This is my thread code");
		}
	}
}

public class threadsPractice {
	public static void main(String ar[]) {
		Mythread th = new Mythread();
		th.start();
//		System.out.println("This is main's thread");
		for(int i =0 ;i<1000;i++) {
			System.out.println("This is main's thread");
		}
	}
}
