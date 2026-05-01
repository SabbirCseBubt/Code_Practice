package Polymorphism;

public class Adder 
{
	
	//-----------Method Overloading----------------------
	
	//Method 1 No Parameter
	void sum() 
	{
		int a =10;
		int b =20;
		System.out.println(a+b);
		
	}
	
	// Method 2: Two int parameters
	
	void sum(int x ,int y) 
	
	{
		System.out.println("Sum of two integers: " + (x + y));
		
		
	}
	
	
	/// Method 3: int + double (different data type)
	
	void sum(int x , double y) 
	{
		
		System.out.println("Sum of two integers: " + (x + y));
		
	}
	
	// Method 4: double + int (different order)
	void sum(double y ,int x) 
	{
		System.out.println("Sum of two integers: " + (x + y));
		
		
	}
	
	// Method 5: Three int parameters
	
	void sum(int x ,int y,int z) 
	{
		
		System.out.println("Sum of two integers: " + (x + y +z));
		
	}
	
	
	
	
	
}
