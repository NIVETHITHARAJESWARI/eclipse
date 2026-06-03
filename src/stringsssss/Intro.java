package stringsssss;
import java. util.Scanner;
public class Intro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc=new Scanner(System.in);
  /*  System.out.println("enter the line2:");
    int s=sc.nextInt();
    System.out.println(s);
    sc.nextLine();
    System.out.println("enter the lines:");
    String t=sc.nextLine();
    System.out.println(t);*/
    
    //palindrome
    System.out.println("enter thevalues:");
    String m=sc.nextLine();
    String rev="";
    for (int i=m.length()-1;i>=0;i--) {
    	rev=rev+m.charAt(i);
    }
    if( m.equals(rev)) {
    	System.out.println("it s a palindrome");
    }
    else {
       System.out.print("not");
    }
	}

}
