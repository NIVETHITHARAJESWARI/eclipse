package methods;

public class Methodover {

		
		void translate() {
			System.out.println("The dog name is John");
		}
		void translate(int age,String month) {
			System.out.println("I am "+age+" Years old and I was born in"+ month);	
		}
		void translate(int a,int b) {
			int c=a+b;
			System.out.println("The sum of my daily treats is"+c);
		}
		static String translate(String bet) {
			return "he like to do "+bet;
			
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			 Methodover obj=new  Methodover();
			 obj.translate();
			 obj.translate(3,"september");
			 obj.translate(3,9);
			System.out.println( Methodover.translate("biting strangers"));
			
			
		}



}
