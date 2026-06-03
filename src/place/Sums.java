package place;
import java.util.Scanner;
import java.util.Arrays;

public class Sums {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		/*int n=sc.nextInt();
		int rev=0;
		int temp=n;
		while(n>0) {
			int digits=n%10;
			rev=rev*10+digits;
			n/=10;
			
		}
		if(temp==rev) {
			System.out.println("it is a palindrome");	}
		else {
			System.out.println("it is not a palindrome");
		}*/
		int n = sc.nextInt();      // size of array
		int[] arr = new int[n];   // array

		for (int i = 0; i < n; i++) {
		    arr[i] = sc.nextInt();
		}

		// frequency logic
		for (int i = 0; i < n; i++) {
		    int count = 1;

		    // skip if already counted
		    if (arr[i] == -1)
		        continue;

		    for (int j = i + 1; j < n; j++) {
		        if (arr[i] == arr[j]) {
		            count++;
		            arr[j] = -1;   // mark as counted
		        }
		    }

		    System.out.println(arr[i] + " -> " + count);
		}


	}}
