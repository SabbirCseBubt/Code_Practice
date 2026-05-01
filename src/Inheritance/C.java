package Inheritance;

public class C extends B
{

	int c;
    void print() 
    {
    	System.out.println("C = " + c);
    	
    
    }
	
	
	public static void main(String[] args) 
	{
	  C c = new C();
	  c.a=50;
	  c.b=60;
	  c.c=70;
	  c.display();
	  c.show();
	  c.print();

	}

}
