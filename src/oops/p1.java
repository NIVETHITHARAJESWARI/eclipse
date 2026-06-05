package oops;

class p1 extends Poly{
	  String name ="p1 nivi";
		int age=21;
		void display(int age,String name) {
			System.out.println("p1 : yuykku");
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		p1 s=new p1();
		s.display(0, null);
		System.out.println(s.name);
		
		Poly p2= new Poly();
		p2.display(0, null);
		System.out.println(p2.name);
		
		
		Poly p3 = new p1();
		p3.display(0, null);
		System.out.println(p3.name);

	}
	

}