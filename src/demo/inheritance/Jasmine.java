package demo.inheritance;

public class Jasmine extends Rose {
	void jasmineDetails() {
		System.out.println("It is not like:");
		super.roseDetails();
	}
	void structureDetails() {
		System.out.println("Because it is White:small:fragrant");
	}

}
