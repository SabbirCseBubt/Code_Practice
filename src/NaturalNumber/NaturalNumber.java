package NaturalNumber;

import java.util.Scanner;

public class NaturalNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Your Number : ");
		int value=sc.nextInt();
		int sum=0;
		for(int i=1;i<=value;i++) 
		{
			sum=sum+i;
		}
		
		System.out.println("Sum of"+value+" Number"+ " Is : "+sum);

	}

}
