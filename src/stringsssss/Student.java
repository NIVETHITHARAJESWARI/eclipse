package stringsssss;

public class Student {
		int id;
		String name;
		Student(){
			System.out.println("No arg");
	}
  Student(int id){
	  this.id=id;
	  System.out.println(this.id);
  }
  Student(Student q){
	  this.id=q.id;
	  System.out.println(this.id);
  }
  public void disp() {
	  System.out.println("Display method");
  }
}