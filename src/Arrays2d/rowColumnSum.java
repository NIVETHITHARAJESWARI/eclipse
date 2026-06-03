package Arrays2d;
import java.util.Scanner;

public class rowColumnSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] a = new int[r][c];

        for(int i=0;i<r;i++)
            for(int j=0;j<c;j++)
                a[i][j] = sc.nextInt();

        for(int i=0;i<r;i++){
            int rowSum = 0;
            for(int j=0;j<c;j++)
                rowSum += a[i][j];
            System.out.println("Row "+i+" sum = "+rowSum);
        }

        for(int j=0;j<c;j++){
            int colSum = 0;
            for(int i=0;i<r;i++)
                colSum += a[i][j];
            System.out.println("Column "+j+" sum = "+colSum);
        }
    }
}
