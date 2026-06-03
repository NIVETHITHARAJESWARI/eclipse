package demo1;
import java.util.Scanner;
public class Myclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value:");
		int x=sc.nextInt();
		System.out.println("your age is" + x + "s");
		System.out.print("enter the byte value:");
		byte y=sc.nextByte();
		System.out.println(y);
		System.out.print("enter the short value:");
		short z=sc.nextShort();
		System.out.println(z);
		System.out.print("enter the float value:");
		float a=sc.nextFloat();
		System.out.println(a);
		System.out.print("enter the char value:");
		char b=sc.next().charAt(0);
		System.out.println(b);
		System.out.print("enter the long value:");
		long  d=sc.nextLong();
		System.out.println(d);
		System.out.print("enter the boolean value:");
		boolean e=sc.nextBoolean();
		System.out.println(e);
		System.out.print("enter the double value:");
		double f=sc.nextDouble();
		System.out.println(f);
		
		
		
		sc.close();
		int k=sc.nextInt();
		

	}

}
