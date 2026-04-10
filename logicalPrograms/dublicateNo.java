package logicalPrograms;

import java.util.HashMap;
import java.util.Map;

public class dublicateNo {

	public static void main(String[] args) {


		
		int arr[]= {1,2,3,4,2,1};
		
		Map<Integer,Integer>map=new HashMap<>();
		
		for(int num :arr)
		{
			map.put(num,map.getOrDefault(num,0)+1);
			
		}
		System.out.println("Dublicate Element : ");
		for(Map.Entry<Integer, Integer> e:map.entrySet())
			
		{
			//System.out.println(map.entrySet());
			if(e.getValue()>1)
			{
				System.out.println(e.getKey());
			}
		}
		

	}

}
