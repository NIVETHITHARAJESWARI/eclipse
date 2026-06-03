package methods;
import java.util.*;
public class Main{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter limit : ");
		int n = scan.nextInt();
		int a[] = new int[n];
		for (int i = 0;i < n;i++) {
			System.out.print("Enter value : ");
			a[i] = scan.nextInt();
		}
		int great = a[0];
		int hello = 0;
		for (int i = 0;i < n;i++) {
			if (a[i] > great) {
				great = a[i];
				hello = i;
			}
		}
		System.out.println("The largest number is " + "'" + great + "'");
		for (int i = hello; i < n - 1; i++) {
		    a[i] = a[i + 1];
		}
		n--;
		int subgreat = a[0];
		for (int i = 0;i < n;i++) {
			if (a[i] > subgreat) {
				subgreat = a[i];
			}
			
		}
		
		System.out.println("The second largest number is " + "'" + subgreat + "'");
		scan.close();
	}
}