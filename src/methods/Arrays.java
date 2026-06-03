package methods;
import java.util.Scanner;

public class Arrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size:");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the values:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Sum
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + a[i];
        }

        // Print array
        System.out.println("Array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        // Odd values
        System.out.println("\nOdd values:");
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 != 0) {
                System.out.print(a[i] + " ");
            }
        }

        // Values at odd index
        System.out.println("\nValues at odd index:");
        for (int i = 0; i < n; i++) {
            if (i % 2 != 0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println("give the element to access the index=");
        int b=sc.nextInt();
        boolean found=false;
        for(int i=0;i<n;i++) {
        	if(b==a[i]) {
        		  System.out.println("The index of the given elament is"+i);
        		found=true;
        		break;
        		
        	}
        	if(!found) {
        	System.out.println("it is not found");
        }}

        //reverse order
        int reverse=
        // Average (INT)
        int avg = sum / n;
        System.out.println("\nAverage = " + avg);

        // Length
        System.out.println("Length = " + a.length);

        // Sum
        System.out.println("Sum = " + sum);

        sc.close();
    }
}
