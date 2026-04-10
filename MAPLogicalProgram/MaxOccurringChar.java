package MAPLogicalProgram;

import java.util.HashMap;
import java.util.Map;

public class MaxOccurringChar {

	public static void main(String[] args) {

     String str="banana";
     
     Map<Character,Integer>map=new HashMap<>();
     
     for(char ch:str.toCharArray())
     {
    	 map.put(ch, map.getOrDefault(ch, 0)+1);
     }
     
      char maxchar=' ';
      int max=0;
      
      for(Map.Entry<Character, Integer> entry:map.entrySet())
      {
    	  if(entry.getValue()>max)
    	  {
    		  max=entry.getValue();
    		  maxchar=entry.getKey();
    	  }
      }
      
      System.out.println(maxchar +" "+max);
	}

}
