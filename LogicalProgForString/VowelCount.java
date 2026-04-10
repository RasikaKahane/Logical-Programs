package LogicalProgForString;

public class VowelCount {

	public static void main(String[] args) {

    String str="Programing";
    int v=0,c=0;
    str=str.toLowerCase();
    
   // for(int i=0;i<=str.length()-1;i++)
    for(char ch: str.toCharArray())
    {
    	//char ch=str.charAt(i);
    	
    	if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u')
    	{
    		v++;
    	}
    		else if(ch>'a' && ch<'z') {
    			
    		c++;	
    	}
    	
    }
    System.out.println("Vowels: " + v);
    System.out.println("Consonants: " + c);
	}

}
