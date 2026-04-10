package LogicalProgForString;

import java.util.LinkedHashSet;

public class RemoveDuplicates1LinkedHashSet {

	public static void main(String[] args) {
 
	  String str="programming";
	  LinkedHashSet<Character> set=new LinkedHashSet<>();
	  
	  for(char ch:str.toCharArray())
	  {
		  set.add(ch);
	  }
	  String result="";
	  
	  for(char ch:set)
	  {
		  result=result+ch;
	  }
	  System.out.println(result);
	}

}
