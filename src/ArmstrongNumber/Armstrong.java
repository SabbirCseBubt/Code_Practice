package ArmstrongNumber;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number=153;
		int temp=number;
		int sum=0;
		while(number>0) 
		
		{
			int rem=number%10;
			sum=sum+(rem*rem*rem);
		   number=number/10;
		   
		}
		
		if(temp==sum) 
		{
			System.out.println("Number is Armstrong");
			
		}
		
		else
		{
			System.out.println("Number is  not a Armstrong");
		}

	}

}
