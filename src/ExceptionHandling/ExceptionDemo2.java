package ExceptionHandling;

import java.util.Scanner;

public class ExceptionDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter position (0-4) :");
		int pos=sc.nextInt();
		System.out.println("Enter Value : ");
		int value=sc.nextInt();
		a[pos]=value;
		System.out.println("Value at position " + pos + " = " + a[pos]);
        sc.close();

	}

}
