package demo1;
import java.util.Scanner;
public class sums {
	 public static void main(String[] args) {
	int a=5;
	int b=6;
	int c=4;	 
	if(a>b) {
		System.out.println("a is greatest");
	}
	else if(b>c) {
		System.out.println("b is the greatest");
	}
	//odd or even
    if(a%b==0) {
    	System.out.println("It is evn number");
    	}
    	else {
    		System.out.println("It is odd number");
    	}
    //student grade
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the marks:");
    int marks=sc.nextInt();
    if(marks>=0 && marks<=100) {
    	if(marks>=90) {
    		System.out.println("Grade O");
    	}
    	else if(marks<90 && marks>=80) {
    		System.out.println("Grade A");
    		
    	}
    	else if(marks<80 &&marks>=70) {
    		System.out.println("grade b");
    	}
    	else if(marks>=60 &&marks<70) {
    		System.out.println("grade c");
    	}
    	else if(marks>=50 &&marks<60) {
    		System.out.println("grade d");}
    	else {
    		System.out.println("Fail");
    	}}
    else {
    	System.out.println("invalid input");
    }
    int k=7;
    switch (k) {
    case 1:System.out.print("January");
    break;
    case 2:System.out.print("Febraury");
    break;
    case 3:System.out.print("March");
    break;
    case 4:System.out.print("April");
    break;
    case 5:System.out.print("May");
    break;
    case 6:System.out.print("June");
    break;
    case 7:System.out.print("August");
    break;
    case 8:System.out.print("September");
    break;
    case 9:System.out.print("October");
    break;
    case 10:System.out.print("November");
    break;
    case 11:System.out.print("December");
    break;
    case 12:System.out.print("July");}
    	
    }
    
    
    }


	 

 