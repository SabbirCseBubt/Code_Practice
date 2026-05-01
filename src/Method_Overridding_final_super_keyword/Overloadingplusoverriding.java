package Method_Overridding_final_super_keyword;


class ABC
{
	void M1(int a) 
	{
		
		System.out.println(a);
	}
	
	
	
	void M2(int b) 
	{
		
		
		System.out.println(b);
		
	}
  

}

class XYZ extends ABC
{
	
	//OVER Riding
	
	void M1(int a ) 
	{
		System.out.println(a*a);
		
	}
	
	void M2(int a , int b) 
	{
		
		System.out.println(a + b);
		
	}





}

public class Overloadingplusoverriding {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		XYZ xyz = new XYZ();
		xyz.M1(10);
		xyz.M2(10, 20);
		xyz.M2(12);
	}

}
