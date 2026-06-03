package stringsssss;
import java.util.Scanner;

public class Sundayhomework {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Sum of prime digits
        System.out.print("Enter a number to find sum of prime digits: ");
        int num = sc.nextInt();
        int digitSum = 0;

        while (num > 0) {
            int digit = num % 10;
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                digitSum += digit;
            }
            num /= 10;
        }
        System.out.println("Sum of prime digits: " + digitSum);
        System.out.println("----------------------------------");

        // 2. Merge two 1D arrays
        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();

        int[] a = new int[n1];
        int[] b = new int[n2];
        int[] mergedArray = new int[n1 + n2];

        System.out.println("Enter elements of first array:");
        for (int i = 0; i < n1; i++) a[i] = sc.nextInt();

        System.out.println("Enter elements of second array:");
        for (int i = 0; i < n2; i++) b[i] = sc.nextInt();

        for (int i = 0; i < n1; i++) mergedArray[i] = a[i];
        for (int i = 0; i < n2; i++) mergedArray[n1 + i] = b[i];

        System.out.println("Merged Array:");
        for (int x : mergedArray) System.out.print(x + " ");
        System.out.println();
        System.out.println("----------------------------------");

        // 3. Row with maximum sum in 2D array
        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] arr = new int[r][cols];

        System.out.println("Enter elements of the 2D array:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < cols; j++)
                arr[i][j] = sc.nextInt();

        int maxSum = Integer.MIN_VALUE;
        int rowIndex = 0;

        for (int i = 0; i < r; i++) {
            int rowSum = 0;
            for (int j = 0; j < cols; j++)
                rowSum += arr[i][j];

            if (rowSum > maxSum) {
                maxSum = rowSum;
                rowIndex = i;
            }
        }

        System.out.println("Row with maximum sum: " + rowIndex);
        System.out.println("Maximum sum: " + maxSum);
        System.out.println("----------------------------------");

        sc.nextLine(); 

        // 4. Count number of words
        System.out.print("Enter a sentence to count words: ");
        String str = sc.nextLine();

        String[] words1 = str.trim().split("\\s+");
        System.out.println("Number of words: " + words1.length);
        System.out.println("----------------------------------");

        // 5. Reverse words using StringBuilder
        System.out.print("Enter a sentence to reverse words: ");
        String sentence = sc.nextLine();

        String[] words2 = sentence.split(" ");
        StringBuilder sb = new StringBuilder();

        for (int i = words2.length - 1; i >= 0; i--) {
            sb.append(words2[i]).append(" ");
        }

        System.out.println("Reversed sentence:");
        System.out.println(sb.toString().trim());

        sc.close();
    }
}

