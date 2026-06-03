package encap;

public class Main {
    public static void main(String[] args) {

     /*   // Student
    	 Student s1 = new Student("Nivethitha");
         Student s2 = new Student("Nivethitha", 20);
         Student s3 = new Student("Nivethitha", 20, "Data Science");

         s1.display();
         s2.display();
         s3.display();

        // Rectangle
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5);
        Rectangle r3 = new Rectangle(4, 6);

        System.out.println("Area (Default): " + r1.area());
        System.out.println("Area (Square): " + r2.area());
        System.out.println("Area (Rectangle): " + r3.area());

        // BankAccount
        BankAccount account = new BankAccount();
        account.deposit(5000);
        account.withdraw(2000);

        System.out.println("Account Balance: " + account.getBalance());*/

        //Employee
        Employee emp = new Employee();
        emp.setSalary(15000);

        System.out.println("Employee Salary: " + emp.getSalary());
    }
}
