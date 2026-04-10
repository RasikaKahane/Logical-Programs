package MAPLogicalProgram;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class sortMapByKeyTreeMap {

	public static void main(String[] args) {


		Map<Integer,String>map=new HashMap<>();
		
		map.put(3, "C");
		map.put(1, "A");
		map.put(2,"B");
		Map<Integer,String>sortmap=new TreeMap<Integer, String>(map);
		System.out.println(sortmap);
		
	}

}
