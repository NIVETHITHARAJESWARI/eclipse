package methods;

public class methodoverloading {

	
	void translate() {
		System.out.println("The dog name is John");
	}
	void translate(int age,String month) {
		System.out.println("I am "+age+" Years old and I was born in"+ month);	
	}
	void translate(int a,int b) {
		int c=a+b;
		System.out.println("The sum of my daily treats is"+c);
	}
	static String translate(String bet) {
		return "he like to do"+bet;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}

}
