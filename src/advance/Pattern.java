package advance;

public class Pattern {

	public static void main(String[] args) {
		

		        // Pattern 1
		        int pa = 6;
		        for (int i = 1; i <= pa; i++) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print("*");
		            }
		            System.out.println();
		        }

		        System.out.println(); // space between patterns

		        // Pattern 2
		        int m = 6;
		        for (int i = m; i >= 1; i--) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print("*");
		            }
		            System.out.println();
		        }
		    }
		


	}

