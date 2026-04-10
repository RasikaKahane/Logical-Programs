package RevisionLogicalProgram;

import java.util.ArrayList;

public class ArrayListObj {

	public static void main(String[] args) {

    ArrayList<String> li=new ArrayList<String>();
    li.add("AA");
    li.add("BB");
    li.add("CC");
    li.add("DD");
    System.out.println(li);
    String str=" ";
    for(int i=0;i<li.size();i++)
    {
    	 System.out.println(li.get(i));
    	//str=str+charAt(i);
    	
    }
    System.out.println(str);
    
    for (String obj : li) 
    {
		System.out.println(obj);
	}

	}

	private static String charAt(int i) {
		// TODO Auto-generated method stub
		return null;
	}

}
