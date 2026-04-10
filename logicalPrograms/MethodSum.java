package logicalPrograms;

public class MethodSum {

	
	public int getTotal(int a,int b)
	{
		return a+b;
	}
	public static void main(String[] args) {

		MethodSum s=new MethodSum();
		int res=s.getTotal(40, 10);
		System.out.println(res);
		
		

	}

}
