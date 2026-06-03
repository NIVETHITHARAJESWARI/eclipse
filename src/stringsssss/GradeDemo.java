package stringsssss;


public class GradeDemo {

    public static void main(String[] args) {

    

    	        // Default
    	        Grade g1 = new Grade();
    	        System.out.println(g1.getMarks());
    	        System.out.println(g1.getResult());

    	        System.out.println();

    	        // Parameterized 
    	        int[] marks = {92, 76, 64};
    	        Grade g2 = new Grade(marks);
    	        System.out.println(g2.getMarks());
    	        System.out.println(g2.getResult());

    	        System.out.println();

    	        // Copy
    	        Grade g3 = new Grade(g2);
    	        System.out.println(g3.getMarks());
    	        System.out.println(g3.getResult());
    	    }
    	


    }

