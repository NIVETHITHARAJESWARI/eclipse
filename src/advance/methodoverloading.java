package advance;

public class methodoverloading {
	int add(int a,int b) {
		return a+b;
	}

	int add(int a,int b,int c) {
		return a+b+c;
	}
	String add( String str1) {
		return str1;
	}
	double add(double a,double b) {
		return a-b;
	}
	void add() {
		System.out.println("hello folks");
	}
	public static void main(String[] args) {
		methodoverloading v=new methodoverloading();
		System.out.println(v.add(20,30));
		System.out.println(v.add(20,30,70));//actual parameters
		System.out.println(v.add("hello"));
		v.add();
		
		
	}

}
