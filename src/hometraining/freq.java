package hometraining;
import java.util.*;
public class freq {
	public  static void freqnum(){
		int []arr= {1,2,1,3,2,4,6,4,6,7};
		HashMap<Integer,Integer>map=new HashMap<>();
		for(int i=0;i<arr.length;i++) {
			if(map.containsKey(arr[i])) {
				map.put(arr[i],map.get(arr[i])+1);
				
			}
			else {
				map.put(arr[i],1);
			}
		}
		for(Map.Entry<Integer,Integer>item:map.entrySet()) {
			System.out.println(item.getKey()+"->"+item.getValue());
			
		}
	}
	public static void freqchar() {
		String s="apple";
		HashMap<Character,Integer>map=new HashMap<>();
		for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
		if(map.containsKey(c)) {
			map.put(c,map.get(c)+1);
		}
		else {
			map.put(c, 1);
		}}
		for(Map.Entry<Character,Integer>item:map.entrySet()) {
			System.out.println(item.getKey()+"->"+item.getValue());
			
		
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		freqchar();
		freqnum();
		

	}

}
		
	
