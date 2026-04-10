package LogicalProgForString;

import java.util.HashMap;
import java.util.Map;

public class CharFrequencyusingMap {

	public static void main(String[] args) {
		
		String str="programming";

     Map<Character,Integer> mp=new HashMap<Character,Integer>();
     
     for(char ch:str.toCharArray())
     {
    	 mp.put(ch, mp.getOrDefault(ch, 0)+1);
     }
     System.out.println(mp);

	}

}
