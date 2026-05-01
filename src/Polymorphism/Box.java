package Polymorphism;

public class Box {
	
	double width , height , depth;
	
	// Constructor 1: No parameters (Default)

	Box()
	{
		
		width = height = depth = 0;
	}
	
	// Constructor 2: Three parameters
    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }
    
    
 // Constructor 3: One parameter (Cube - all sides same)
    Box(double len) {
        width = height = depth = len;
    }
	
	
	// Method to calculate volume
    double volume() {
        return width * height * depth;
    }

	public static void main(String[] args)
	{
		
		Box b= new Box();
		System.out.println("Volume b1: " + b.volume());
		Box b2 = new Box(10.5, 15.5, 5.0);     // Three parameters
        System.out.println("Volume b2: " + b2.volume());
        Box b3 = new Box(10.5);                // One parameter
        System.out.println("Volume b3: " + b3.volume());
	}

}
