package methods;

public class Patterns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=5;
		for(int i=1;i<=a;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
		
			}
			System.out.println();
		}

		//left tranagle
		int b=5;
		for (int i=b;i<=b&& i>0;i--) {w
			for(int j=i;j<=i&&j>0;j--) {
				System.out.print("*");
			}   
			System.out.println();
		}
		//equi triangle
		int c=5;
		for(int i=1;i<=c;i++) {
			for(int s=1;s<=c-i;s++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
