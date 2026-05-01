package Day_5_Loops;

public class NumberOfDigits {

	public static void main(String[] args)
	
	{
		int number=12345;
		int count=0;
		
		while(number!=0) 
		{
			int rem= number%10;
			number=number/10;
			count++;
		}
		 
		System.out.println("Number Of Digits are : " +count );
		
		
		
		

	}

}
