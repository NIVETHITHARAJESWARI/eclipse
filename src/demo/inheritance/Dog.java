package demo.inheritance;

public class Dog extends Animal {
	void eat() {
		super.eat();
		System.out.println("Dog:Eat");
	}
    void bark() {
    	System.out.println(super.id);
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
