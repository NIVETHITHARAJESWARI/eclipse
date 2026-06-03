package demo;
import java.util.Scanner;
public class homework {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//gcd
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a value:");
		int a1=sc.nextInt();
		System.out.println("enter the b value:");
		int b1=sc.nextInt();
		int gcd=1;
		for(int i=1;i<=a1&&i<=b1;i++) {
		if(a1%i==0 && b1%i==0) {
		gcd=i;
		
		}
		
	}
		System.out.println(gcd);
		
		//calculator
		System.out.println("enter num1:");
		int a=sc.nextInt();
		System.out.println("enter num1:");
		int b=sc.nextInt();
		System.out.println("Enter the operator'like+,_,*,%,/");
		char op=sc.next().charAt(0);
		switch(op) {
		case '+':
			System.out.println("addition"+(a+b));
			break;
		case '-':
			System.out.println("subraction"+(a-b));
			break;
		case '*':
			System.out.println("multiply"+(a*b));
			break;
		case '/':
			if(b!=0) {
				System.out.println("Divisor"+(a/b));}
			
			else {
				System.out.println("invlid number b");}
		        break;
		case '%':
	 	    if(b!=0) {
			 System.out.println(a%b);}//its not neccesarry to b to be smaller than a
		
		    else {
			System.out.println("invlid number b");}
	           break;
		}
		//power of  a number without math function

		        System.out.println("Enter the number:");
		        int num = sc.nextInt();

		        System.out.println("Enter the power value:");
		        int up = sc.nextInt();

		        int result = 1;

		        for(int i = 1; i <= up; i++) {
		            result = result * num;
		        }

		        System.out.println("Result = " + result);
		    
		
/*//electricity bill
		        System.out.println(" no of units:");
		        int units = sc.nextInt();

		        int bill = 0;

		        if(units <= 100) {
		            bill = units * 1;
		        }
		        else if(units <= 200) {
		            bill = (100 * 1) + (units - 100) * 2;
		        }
		        else {
		            bill = (100 * 1) + (100 * 2) + (units - 200) * 3;
		        }

		        System.out.println("Electricity Bill = ₹" + bill);*/
		        //gcd usng euclidean
		        int a=30;
		        int b=20;
		        while (b != 0) {
		            int temp = b;
		            b = a % b;
		            a = temp;
		        }
                  System.out.println()
		        }
		    }
	
	
	}
