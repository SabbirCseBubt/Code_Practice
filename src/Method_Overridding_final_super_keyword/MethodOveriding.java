package Method_Overridding_final_super_keyword;


class Bank
{
	
  double getRateOfInterest() 
  {
	  
	  return 0.0;
	  
  }

}

class ICICI extends Bank
{
	
	double getRateOfInterest() 
	  {
		  
		  return 10.5;
		  
	  }


}


class SBI extends Bank
{
	double getRateOfInterest() 
	  {
		  
		  return 11.5;
		  
	  }


} 




public class MethodOveriding 
{
	public static void main(String[] args) 
	{
		
		
		MethodOveriding mo= new MethodOveriding();
		
		ICICI ic = new ICICI();
	double value =	ic.getRateOfInterest();
	System.out.println(value);
	
	SBI sb = new SBI();
	double value1=	sb.getRateOfInterest();
	System.out.println(value1);
		
	}

}
