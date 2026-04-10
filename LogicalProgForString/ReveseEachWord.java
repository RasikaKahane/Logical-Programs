package LogicalProgForString;

public class ReveseEachWord {

	public static void main(String[] args) {

    String str="Java is a programming Language";
    String result=" ";
    String []words=str.split(" ");
    for(String word:words)
    {
    	String revWord="";
    	
    	for(int i=word.length()-1;i>=0;i--)
    	{
    		revWord=revWord+word.charAt(i);
    	}
    	result=result+revWord+" ";
    	
    }
    System.out.println(result);

	}

}
