package Arrays2d;

import java.util.Scanner;

public class Twod {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // First matrix
        System.out.println("Enter number of rows:");
        int r = sc.nextInt();

        System.out.println("Enter number of columns:");
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter " + (r * c) + " elements:");
        for (int i = 0; i < r; i++) {    
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Second matrix
        System.out.println("Enter number of rows2:");
        int k = sc.nextInt();

        System.out.println("Enter number of columns2:");
        int l = sc.nextInt();

        int[][] b = new int[k][l];

        System.out.println("Enter " + (k * l) + " elements:");
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        // Check size condition
        if (r != k || c != l) {
            System.out.println("Addition not possible. Matrix sizes are different.");
        } else {
            int[][] sum = new int[r][c];

            // Addition logic
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    sum[i][j] = a[i][j] + b[i][j];
                }
            }

            // Output sum matrix
            System.out.println("Sum of two 2D arrays:");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    System.out.print(sum[i][j] + " ");
                }
                System.out.println();
            }
        }

        sc.close();
    }
}
