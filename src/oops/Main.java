package oops;
import java.util.*;

public class Main {

    // 1) Transpose Matrix
    static void transposeMatrix(Scanner sc) {
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                arr[r][c] = sc.nextInt();
            }
        }

        int[][] trans = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                trans[c][r] = arr[r][c];
            }
        }

        for (int r = 0; r < cols; r++) {
            for (int c = 0; c < rows; c++) {
                System.out.print(trans[r][c] + " ");
            }
            System.out.println();
        }
    }

    
    static void medianOfTwoArrays(Scanner sc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < n; i++) b[i] = sc.nextInt();

        int[] merged = new int[2 * n];
        int k = 0;

        for (int i = 0; i < n; i++) merged[k++] = a[i];
        for (int i = 0; i < n; i++) merged[k++] = b[i];

        Arrays.sort(merged);

        
        double median = (merged[n - 1] + merged[n]) / 2.0;
        System.out.println(median);
    }

    
    static void removeDuplicatesInString(Scanner sc) {
        sc.nextLine(); 
        String s = sc.nextLine();

        StringBuilder result = new StringBuilder();
        boolean[] seen = new boolean[256]; 

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < 256 && !seen[ch]) {
                seen[ch] = true;
                result.append(ch);
            } else if (ch >= 256) {
               
                if (result.indexOf(String.valueOf(ch)) == -1) result.append(ch);
            }
        }

        System.out.println(result.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        int choice = sc.nextInt();

        if (choice == 1) {
            transposeMatrix(sc);
        } else if (choice == 2) {
            medianOfTwoArrays(sc);
        } else if (choice == 3) {
            removeDuplicatesInString(sc);
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
