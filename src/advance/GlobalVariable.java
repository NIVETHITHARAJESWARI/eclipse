package advance;

public class GlobalVariable {
	

	    // 🔹 Global variable (static)
	    static String collegeName = "KGISL Institute of Technology";

	    static void displayCollege() {
	        System.out.println("College Name: " + collegeName);
	    }

	    public static void main(String[] args) {

	        // Accessing global variable directly
	        displayCollege();
	    }
	}
