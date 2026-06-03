package advance;
class StaticVariable {

    //  Static variable
    static int count = 0;

    StaticVariable() {
        count++;
    }

    static void displayCount() {
        System.out.println("Count = " + count);
    }

    public static void main(String[] args) {

         new StaticVariable();
        new StaticVariable();
        new StaticVariable();

        StaticVariable.displayCount();
    }
}
