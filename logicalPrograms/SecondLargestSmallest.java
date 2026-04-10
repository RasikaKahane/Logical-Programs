package logicalPrograms;

public class SecondLargestSmallest {

	public static void main(String[] args) {
		
		int arr[]= {3,15,18,36,85,40,1};
		
		int largest=Integer.MIN_VALUE;
		int secondlargest=Integer.MIN_VALUE;
		
		int smallest=Integer.MAX_VALUE;
		int secondsmallest=Integer.MAX_VALUE;
		
		for(int num:arr)
		{
			if(num>largest)
			{
				secondlargest=largest;
				largest=num;
			}else if(num > secondlargest && num!=largest)
			{
				secondlargest=num;
			}
			
			if(num<smallest)
			{
				secondsmallest=smallest;
				smallest=num;
			}else if(num<secondsmallest && num!=smallest)
			{
				secondsmallest=num;
			}
		}
		System.out.println("2nd Largest: " + secondlargest);
        System.out.println("2nd Smallest: " + secondsmallest);
	}

}
