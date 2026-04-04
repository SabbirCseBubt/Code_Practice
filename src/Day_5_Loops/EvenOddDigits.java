package Day_5_Loops;

public class EvenOddDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number =12345;
		int even_count=0;
		int odd_count=0;
		while(number!=0) 
		{
			int rem=number%10;
			number=number/10;
			if(rem%2==0) 
			{
				even_count++;
				
			}
			else 
			{
				odd_count++;
				
			}
			
			
			
		}
		
		System.out.println(" Number of Even Digits" +" "+ even_count);
		System.out.println(" Number of Odd Digits" +" "+ odd_count);

	}

}
