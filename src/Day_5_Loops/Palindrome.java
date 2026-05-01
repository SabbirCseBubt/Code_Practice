package Day_5_Loops;

public class Palindrome {

	public static void main(String[] args) {
		int actual_number =121;
		int temp=actual_number;
		int reverse=0;
		
		while(actual_number!=0) 
		{
			int rem=actual_number%10;
			actual_number=actual_number/10;
		    reverse=reverse*10+rem;
			
			
		}
		
		
		
		
		if(temp==reverse) 
		{
			System.out.println("Number is a Palindrome");
		}
		
		else 
		{
			System.out.println("Number is Not a Palindrome");
			
		}

	}

}
