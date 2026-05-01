package StrongNumber;

public class StrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number=125;
		
		int sum=0;
		int temp=number;
		while(number!=0) 
		{
			int fact=1;
			int rem= number%10;
			for(int i=rem; i>=1;i--) 
			{
				
				fact=fact*i;
				
			}
			
			sum=sum+fact;
			
			number=number/10;
			
		}
		
		if(temp==sum) 
		{
			System.out.println("Number is a Perfect Number");
			
		}
		
		else {
			
			System.out.println("Number is Not a Perfect Number");
		}

	}

}
