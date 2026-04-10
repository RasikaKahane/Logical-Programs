package MAPLogicalProgram;

import java.util.HashMap;
import java.util.Map;

public class NonRepChar {

	public static void main(String[] args) {


	String str="java";
	
	Map<Character,Integer> map=new HashMap<>();
	
	for(char ch:str.toCharArray())
	{
		map.put(ch, map.getOrDefault(ch, 0)+1);
	}
	
	for(Map.Entry<Character, Integer> e: map.entrySet())
	{
		System.out.println("First Non-Repeted :" +e.getKey());
		break;
	}

	}

}
