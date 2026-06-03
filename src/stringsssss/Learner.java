package stringsssss;

public class Learner {

	public static void main(String[] args) {
		Student s=new Student();
		Student s1=new Student(5);
		Student s3=new Student(s1);
		s.id=5;
		s.name="John";
		s.disp();

	}

}
