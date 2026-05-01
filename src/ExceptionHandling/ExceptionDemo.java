package ExceptionHandling;

import java.util.Scanner;

public class ExceptionDemo {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		System.out.println("Program Started");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a Number");
		int num=sc.nextInt();
		int result=100/num;
		System.out.println("Result = " + result);
        System.out.println("Program Completed");
        sc.close();
		

	}

}
