package MethodsandConstructors;

public class UserDefinedMethods 

{
	
	
	// Category 1  No Parameter No Return Value
	
	void m1() 
	{
		
		System.out.println("Category 1  No Parameter No Return Value");
	}
	
	
	// Category 2: No parameters, Returns value
	
    String m2() 
    {
    	
    	return "Category 2  No Parameter  Return Value";
    	
    }
    
    
 // Category 3: Takes parameters, No return value
    
    void m3(String s) 
    {
    	
    	System.out.println(s);
    	
    	
    }
    
    // Category 3: Takes parameters, return value
     int sum(int a , int b) 
     {
    	 int total=a+b;
    	 System.out.println("Inside Class A"+total);
    	 return total;
    	 
     }
	

}
