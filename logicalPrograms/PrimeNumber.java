package logicalPrograms;

public class PrimeNumber {

	public static void main(String[] args) {


		 int num=7;
		 boolean isprime=true;
		 
		 if(num<=1)
		 isprime=false;
		 
		 for(int i=2;i<=num/2;i++)
		 {
			 if(num %i==0)
			 {
				 isprime=false;
				 break;
			 }
		 }
		 
		 System.out.println(isprime? "prime" : "Not Prime");

	}

}
