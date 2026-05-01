package This_Static_Keyword;

public class Static_Keyword

{  
	
	static String companyName="xAI Crop";
	 int empId;
	 String empName;
	 
	 Static_Keyword(int empId ,String empName)
	 {
		 this.empId=empId;
		 this.empName=empName;
		 
		 
	 }
	 
	 void display() 
	 {
		 
		 System.out.println("ID :" + empId + " Emp Name :" +empName + " Company Name :" + companyName);
		 
	 }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	public static void main(String[] args)
	
	{
		// TODO Auto-generated method stub
		Static_Keyword sk = new Static_Keyword(101,"Sabbir");
		Static_Keyword sk1 = new Static_Keyword(102,"Haque");
		sk.display();
		sk1.display();
		// Change static variable - reflects in all objects
		Static_Keyword.companyName = "xAI Bangladesh";
		System.out.println("\nAfter changing company name:");
        sk.display();
        sk1.display();
		

	}

}
