package Temp;
class MyThreads implements Runnable{
	private Thread th ;
	private String Name;
	private int sleepTime ;
	public MyThreads(String Name) {
		this.Name =  Name;
		this.sleepTime = 0 ;
	}
	public void run() {
		System.out.println("Hello");
		try {
			Thread.sleep(sleepTime);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("" + th.getName() + " is running");
		System.out.println(th.isAlive());
	}
	public void start(int sleepTime , int priority) {
		this.sleepTime = sleepTime ;
		if(th == null) {
			th = new Thread(this , this.Name);
		}
		th.setPriority(priority);
		th.start();
	}
	public Thread getTh() {
		return th;
	}
}
public class threadPractive2 {
	public static void main(String ar[]) {
//		MyThreads th = new MyThreads("Thread");
//		th.start(0,5);
//		try {
//			th.getTh().wait();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		System.out.println("main " + th.getTh().isAlive());
		Thread t1 = new Thread(() -> {

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        });

        System.out.println("Before start: " + t1.getState());

        t1.start();

        System.out.println("After start: " + t1.getState());

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("During execution: " + t1.getState());

        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("After completion: " + t1.getState());
	}
}
