package thread;

public class ThreadMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub'
		Demothread t1=new Demothread("T1",Thread.MIN_PRIORITY);
		Demothread t2=new Demothread("T2",Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
        t1.join();
        System.out.println("Main thread resumes after"+t1.getName());
	}

}
