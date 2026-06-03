package thread;

public class Demothread extends Thread {
	Demothread(String name,int priority){
		setName(name);
		setPriority(priority);
	}
	public void run() {
		try {
			System.out.println(getName());
			System.out.println(getName()
+"started|Priority:"+getPriority());	
			Thread.sleep(5000);
			System.out.println(getName()+"finished");
			
		}catch(Exception e) {
			System.out.println(e);
		}
	}


}
