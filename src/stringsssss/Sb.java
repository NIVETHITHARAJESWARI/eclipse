package stringsssss;

public class Sb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer s=new StringBuffer("Java programming");
		System.out.println("Length: "+ s.length());
		s.append("!!!");
		System.out.println("Modified String: "+s);
		s.insert(5,"Hello ");
		System.out.println("Insert: "+s);
		s.replace(11, 22, "code");
		System.out.println("Replace :"+s);
		s.delete(5, 11);
		System.out.println("Delete: "+s);
		s.reverse();
		System.out.println("Reeverse: " +s);
		System.out.println("Capacity: "+ s.capacity());
		System.out.println("Char at: "+ s.charAt(4));
		s.setCharAt(4, 'e');
		System.out.println("Set character: "+ s);
		System.out.println("Substring: " + s.substring(5));
		String c=s.toString();
		System.out.println("Converted to String: "+c);
		
		
		
		
		//stringbuilder
		 String s1="Java";
	        StringBuilder sb = new StringBuilder(s1);
	        System.out.println("Initial value: " + sb);
	        sb.append(" Programming");
	        System.out.println("After append(): " + sb);
	        sb.insert(4, " Language");
	        System.out.println("After insert(): " + sb);
	        sb.replace(0, 4, "Core");
	        System.out.println("After replace(): " + sb);
	        sb.delete(4, 13);
	        System.out.println("After delete(): " + sb);
	        sb.deleteCharAt(4);
	        System.out.println("After deleteCharAt(): " + sb);
	        sb.reverse();
	        System.out.println("After reverse(): " + sb);
	        sb.reverse();
	        System.out.println("Length: " + sb.length());
	        System.out.println("Capacity: " + sb.capacity());
	        System.out.println("Character at index 1: " + sb.charAt(1));
	        sb.setCharAt(0, 'L');
	        System.out.println("After setCharAt(): " + sb);
	        System.out.println("Substring (0 to 4): " + sb.substring(0, 4));
	        System.out.println("Index of 'gram': " + sb.indexOf("gram"));
	        System.out.println("Last index of 'a': " + sb.lastIndexOf("a"));
	        sb.setLength(4);
	        System.out.println("After setLength(): " + sb);
	        sb.ensureCapacity(50);
	        System.out.println("After ensureCapacity(): " + sb.capacity());
	        String normalString = sb.toString();
	        System.out.println("Converted to String: " + normalString);

	}

}
