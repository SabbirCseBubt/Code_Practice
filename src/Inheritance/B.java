package Inheritance;

public class B extends A{
	int b;
	void show() 
	{
		System.out.println("Value of B is "+b);
		
	}
	
	 public static void main(String[] args) 
	 {
		 
		 B b=new B();
		 b.a=10;
		 b.b=20;
		 b.display();
		 b.show();
		 
	 }

}
