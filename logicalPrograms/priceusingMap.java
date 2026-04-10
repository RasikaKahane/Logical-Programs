package logicalPrograms;

import java.util.HashMap;
import java.util.Map;

public class priceusingMap {

	public static void main(String[] args) {

    Map<String,Integer> mp=new HashMap<>();
    
    mp.put("T-shirt", 1500);
    mp.put("Jaket", 800);
    mp.put("TV", 15000);
    mp.put("Mobile", 350000);
    
     for(Map.Entry<String, Integer> entry:mp.entrySet())
     {
      System.out.println("Product name " +entry.getKey()+ " :Price"+ entry.getValue());
     }

	}

}
