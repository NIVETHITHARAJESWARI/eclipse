package training_2;

public class arr2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][]matrix= {{1,2,3,4},{2,3,4,5}};
		int sum=0;
		for(int row=0;row<matrix.length;row++) {
			for(int col=0;col<matrix[row].length;col++) {
				sum+=matrix[row][col];
			}
		}
		System.out.println(sum);

	}

}
