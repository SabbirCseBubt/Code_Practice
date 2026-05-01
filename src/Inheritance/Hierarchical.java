package Inheritance;

public class Hierarchical extends A{
	void hierarchial() 
	{
		
		System.out.println("this is a Hierarchical class method");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hierarchical h= new Hierarchical();
		h.a=100;
		h.display();
		h.hierarchial();

	}

}
