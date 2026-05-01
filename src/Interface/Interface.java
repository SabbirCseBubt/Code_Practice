package Interface;

interface Shape
{
	
 //variables are final and static by default
	int length=10;
	int width=20;
	
	//abstract method (no body)
	
	void circle();
	
	
	//default method 
     default	void square() 
	{
		
    	 System.out.println("This is square");	
		
	}

     
     //static method
     static void rectangle() 
     {
    	 
    	 System.out.println("This is rectangle");
    	 
     }




}

class InterfaceDemo implements Shape


{
	public void circle() 
	{
		
		System.out.println("This is circle");
		
	}
	
	
	public void square() 
	{
		
		System.out.println("This is square - overridden");
		
	}
	
	
}






















public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
