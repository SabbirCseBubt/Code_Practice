package Method_Overridding_final_super_keyword;

class Animal
{
	
 String color="White";
 void eat() 
 {
	 System.out.println("Super Class Eating");
	 
	 
 }


}


class Dog extends Animal
{
	
  String color ="Black";
  void displayColor() 
  {
	  
	  System.out.println("Child Color : " + color);
	  System.out.println("Parent Color : " + super.color);
	  
	  
  }
  
  void eat() 
  {
	  super.eat();
	  System.out.println("Dog is Eating");
	  
  }


}

public class Super {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d = new Dog();
		d.eat();
	}

}
