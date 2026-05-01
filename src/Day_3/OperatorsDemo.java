package Day_3;

public class OperatorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Arithmetic Operators  + - * / %
		
		int a =20 , b=10;
		System.out.println("Sum Of a and b is : "+" "+(a+b));
		System.out.println("Difference Between Of a and b is : "+" "+(a-b));
		System.out.println("Multiplication  Of a and b is : "+" "+(a*b));
		System.out.println("Division  Of a and b is : "+" "+(a/b));
		System.out.println("Reminder Of a and b is : "+" "+(a%b));
		
		
		//Relational/ Comparison Operators > >= < <= != ==
		// Return boolean value - true or false
		
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		System.out.println(a!=b);
		
		 // Logical Operators && || !
		// returns boolean value - true/false
		//works between 2 boolean values
		
		boolean x=true;
		boolean y =false;
		
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		System.out.println(!y);
		
		
		boolean b1= 20>10;
		System.out.println(b1);
		
		boolean b2=10>20;
		System.out.println(b2);
		
		System.out.println((10<20)&&(20>10));
		System.out.println((10>20)||(10<20));
		
		System.out.println(!(10>20));
		

	}

}
