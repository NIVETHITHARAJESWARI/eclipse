package demo1;

import java.util.Scanner;

public class escape {

    public static void main(String[] args) {

 
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;
        int product = 1;
        int var = n;

        while (var > 0) {
            int digit = var % 10;
            sum += digit;
            product *= digit;
            var /= 10;
        }

        if (sum == product)
            System.out.println(n + " is a spy number");
        else
            System.out.println(n + " is NOT a spy number");

        sc.close();
    }
}

        
