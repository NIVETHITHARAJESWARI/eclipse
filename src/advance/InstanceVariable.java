package advance;

public class InstanceVariable {


	    // 🔹 Instance variables
	    String name;
	    int rollNo;

	    void display() {
	        System.out.println("Name    : " + name);
	        System.out.println("Roll No : " + rollNo);
	    }

	    public static void main(String[] args) {

	        InstanceVariable obj1 = new InstanceVariable();
	        InstanceVariable obj2 = new InstanceVariable();

	        // Assigning values to instance variables
	        obj1.name = "Nivethitha";
	        obj1.rollNo = 39;

	        obj2.name = "Swathi";
	        obj2.rollNo = 48;

	        obj1.display();
	        obj2.display();
	    }
	}
