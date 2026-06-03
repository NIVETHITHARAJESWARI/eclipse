package encap;

class Employee {
    private double salary;

    // Setter 
   public  void setSalary(double salary) {
        if (salary > 10000) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be greater than 10,000");
        }
    }

    // Getter
  public   double getSalary() {
        return salary;
    }
}



