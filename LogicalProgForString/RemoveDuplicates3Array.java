package LogicalProgForString;

public class RemoveDuplicates3Array {

	public static void main(String[] args) {
		String str="programming";
		boolean [] visit=new boolean[256];
		String result="";
		
		for(char ch:str.toCharArray())
		{
			if(!visit[ch])
			{
				result=result+ch;
				visit[ch]=true;
			}
		}
		
		System.out.println(result);
	}

}
