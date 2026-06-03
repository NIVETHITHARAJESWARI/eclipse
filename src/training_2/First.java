package training_2;
public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []mark= {10,20,50,30,40};
		int largest=mark[0];
		int sec_largest=mark[0];
		for(int i=1;i<mark.length;i++) {
			if(mark[i]>largest) {
				sec_largest=largest;
				largest=mark[i];
				
				
			}
			else if(mark[i]>sec_largest && mark[i]!=largest) {
				sec_largest=mark[i];
			}
			
		}
		System.out.println(sec_largest);
	}

}
