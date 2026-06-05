package hometraining;
import java.util.*;
public class Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String>map=new HashMap<>();
		map.put(1,"Nive");
		map.put(2,"Value");
		System.out.println(map);
		System.out.println(map.get(1));
		map.put(3, "Mugesh");
		map.remove(2);
		System.out.println(map);
		System.out.println(map.containsValue("Nive"));
		System.out.println(map.containsKey(2));
		for(Map.Entry<Integer,String>item:map.entrySet()) {
			System.out.println(item.getKey()+"-> "+item.getValue());
			
		}

	}

}