package LogicalProgForString;


import java.util.LinkedHashSet;


public class RemoveDuplicates {

	public static void main(String[] args) {

    String str ="programming";
    String result=" ";
    
    LinkedHashSet<Character> lhs=new LinkedHashSet<>();
    
    for(char ch:str.toCharArray())
    
    	lhs.add(ch);
    System.out.println(lhs);
    	
    for(char ch :lhs)
    
    	result=result+ch;	
    System.out.println(result);
	}
}
