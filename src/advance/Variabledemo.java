package advance;


class VariableDemo {

    //Instance
    int score = 75;

    //Static
    static String courseName = "Java Programming";

    //Final
    final int MAX_SCORE = 100;

    void showDetails() {
        //Local
        String status;

        if (score >= 50)
            status = "Passed";
        else
            status = "Failed";

        System.out.println("Course Name  : " + courseName);
        System.out.println("Score        : " + score);
        System.out.println("Status       : " + status);
        System.out.println("Max Score    : " + MAX_SCORE);
    }

    public static void main(String[] args) {

        VariableDemo v1 = new VariableDemo();
        VariableDemo v2 = new VariableDemo();

        System.out.println("=== Before Changes ===");
        v1.showDetails();

        // Change instance
        v1.score = 45;

        // Change static variable
        VariableDemo.courseName = "Advanced Java";

        System.out.println("\n=== After Changes ===");
        v1.showDetails();
        v2.showDetails();
    }
}
