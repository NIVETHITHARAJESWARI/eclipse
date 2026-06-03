package training_2;

public class str1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Java";
		s=s.concat("program");
		System.out.println(s);
		String jav="anbe Sivam";
		System.out.println(jav.substring(2,4));
		String v="A"
				+ "nbe sivam";
		int count=0;
		v=v.toLowerCase();
		for(int i=0;i<v.length();i++) {
			char ch=v.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
		}
		System.out.println(count);
		
	}

}
