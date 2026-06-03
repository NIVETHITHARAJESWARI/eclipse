package advance;

public class Variables {
String stuname;
int rollno;
int marks;
static int totalstudents=0;
final String global="Kgisl intitute of technology";


Variables(String name,int rollno,int marks){
this.stuname=name;
this.rollno=rollno;
this.marks=marks;
totalstudents++;
 }




void calculations()
{	
	final int pasmarks=40;
	String  grade;
	if(marks>=80) {
		grade="A";
		
}
	else if(marks>=60) {
		grade="B";
	}
	else if(marks>=40) {
		grade="C";
	}
	else {
		grade="Fail";
		
				
	}
	
	System.out.println("Studentname="+stuname);
	System.out.println("rollno="+rollno);
	System.out.println("marks="+marks);
	System.out.println("grade="+grade);
	System.out.println();
}
	
	public static void main(String[] args) {
}
		// TODO Auto-generated method stub
	 Variables st1=new Variables("Nivethitha",39,81);
	 Variables st2=new Variables("swathi",48,90);
	 st1.calculations();
	 st2.calculations();
	System.out.println("totl students="+totalstudents);

	}

}

