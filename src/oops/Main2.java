package oops;

import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read length (same for both arrays)
        int n = sc.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];

        // Input array A
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Input array B
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        // Merge into one array
        int[] merged = new int[2 * n];
        int k = 0;

        for (int i = 0; i < n; i++) merged[k++] = a[i];
        for (int i = 0; i < n; i++) merged[k++] = b[i];

        // Sort merged array
        Arrays.sort(merged);

        // Find median (total elements = 2n → always even)
        double median = (merged[n - 1] + merged[n]) / 2.0;

        System.out.println(median);
    }
}