package Factorial;

public class Factorial {

	public static void main(String[] args) {
		int number=5;
		int fact=1;
		
		for(int i=number;i>=1;i--) 
		{
			
			fact=i*fact;
			
		}
		
		System.out.println("Factorial Of Number "+number +"  Is : "+fact);

	}

}
