package demo.poly;

public class Maincalculate {

    public static void main(String[] args) {

        Calcutae calc = new Calcutae();

        System.out.println(calc.cal(1, 2));        
        System.out.println(calc.cal(1.0, 2.0));    
        System.out.println(calc.cal(1, 2, 3));     
        System.out.println(calc.cal(10.0, 5));     
    }
}
