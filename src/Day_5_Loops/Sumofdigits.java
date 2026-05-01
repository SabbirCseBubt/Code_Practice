package Day_5_Loops;

public class Sumofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number=123456;
		int temp= number;
		int sum=0;
		while(number!=0) 
		{
			int rem=number%10;
			number=number/10;
			
			sum=sum+rem;
			
			
			
			
		}
		
		System.out.println("Sum of Digits of "+ temp + " is " + sum);

	}

}
