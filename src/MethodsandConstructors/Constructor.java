package MethodsandConstructors;

public class Constructor 
{
	
	int sId;
	String sName;
	char grade;
	
	//default constructor
	
	Constructor()
	{
		
		sId=100;
		sName="Sabbir";
		grade='A';
		
		//System.out.println(sId+" "+sName+" "+grade);
		
	}
	
	Constructor(int id, String name, char gr)
	{
		sId=id;
		sName=name;
		grade=gr;
		
		//System.out.println(sId+" "+sName+" "+grade);
		
		
	}
	
	
	void display() 
	{
		
		System.out.println(sId+" "+sName+" "+grade);
	}
	
	
	
	

}
