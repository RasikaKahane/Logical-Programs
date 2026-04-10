package LogicalProgForString;

public class reverseStrusingtoCharArray {

	public static void main(String[] args) {
	
		String str="java programming";
		char []ch=str.toCharArray();
		for(int i=ch.length-1;i>=0;i--)
		{
			System.out.print(ch[i]);
		}
		

	}

}
