package demo1;

public class Variables {

    // Instance variable (belongs to object)
    int instanceVar = 10;

    // Static variable (belongs to class)
    static String staticVar = "I am static";

    // Final variable (constant)
    final double finalVar = 3.14;

    // Method to display variables
    void display() {

        // Local variable (inside method)
        int localVar = 50;

        System.out.println("Local Variable   : " + localVar);
        System.out.println("Instance Variable: " + instanceVar);
        System.out.println("Static Variable  : " + staticVar);
        System.out.println("Final Variable   : " + finalVar);
        System.out.println("-------------------------------");
    }

    public static void main(String[] args) {

        System.out.println("----- BEFORE -----");

        // Create objects
        Variables obj1 = new Variables();
        Variables obj2 = new Variables();

        // Display values
        obj1.display();

        // Modify instance variable (affects only obj1)
        obj1.instanceVar = 9;

        // Modify static variable (affects all objects)
        Variables.staticVar = "Static value changed";

        System.out.println("----- AFTER -----");

        System.out.println("obj1 Instance Variable: " + obj1.instanceVar);
        System.out.println("obj2 Instance Variable: " + obj2.instanceVar);

        System.out.println("Static Variable via obj1: " + Variables.staticVar);
        System.out.println("Static Variable via obj2: " + Variables.staticVar);
        //pattern
        int n=5;
        for(int i=1;i<=n;i++) {
        	for( int j=1;j<=i;j++) {
        		System.out.print("*");
        	}
        	System.out.println();
        	
        	}
        }
    
}

