package imparray;
import java.util.Scanner;


public class Firstsecond {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int []arr=new int[n];
		for(int i =0;i<n;i++) {
			arr[i]=sc.nextInt();
			
		}
		int mid=arr.length/2;
		for(int i=0;i<mid;i++) {
			for(int j=0;j<mid;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
			for(int j=mid;j<n-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
			
		}
		for(int i = 0; i < n; i++) {
		System.out.print(arr[i]+" ");}
		
	}
	

}
