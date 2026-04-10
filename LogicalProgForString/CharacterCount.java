package LogicalProgForString;

import java.util.HashMap;
import java.util.Map;


public class CharacterCount {

	public static void main(String[] args) {
		
		String str="programming";
		
		Map<Character,Integer> mp=new HashMap<>();
		
		for(char ch:str.toCharArray())
		mp.put(ch, mp.getOrDefault(ch, 0)+1);
		
		for(Map.Entry<Character, Integer> entry: mp.entrySet())
		{
			System.out.println(entry.getKey() +":"+entry.getValue());
		}
	}

}
