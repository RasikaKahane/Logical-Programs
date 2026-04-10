package MAPLogicalProgram;

import java.util.HashMap;
import java.util.Map;

public class DublicateWordMap {

	public static void main(String[] args) {

     String str="Java is eassy and Java is powerfull";
     String word[]=str.split(" ");
     
     Map<String,Integer>map=new HashMap<>();
     
     for(String w:word)
     {
    	 map.put(w, map.getOrDefault(w, 0)+1);
    	
     }
     System.out.println(map);
     

	}

}
