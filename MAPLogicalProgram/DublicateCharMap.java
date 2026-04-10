package MAPLogicalProgram;

import java.util.HashMap;
import java.util.Map;

public class DublicateCharMap {

	public static void main(String[] args) {

     String str="Java";
     
     Map<Character,Integer>map=new HashMap<>();
     for(char ch :str.toCharArray())
     {
    	 
    	 map.put(ch, map.getOrDefault(ch, 0)+1);
     }
    	 System.out.println(map);
    	     
	}

}

