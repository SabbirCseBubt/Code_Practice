package Day_3;

public class TernaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//var = exp ? result1 : reslut2
		
		int a =100 , b=200  ;
		
	 int result = (a>b) ? a : b;
	 System.out.println(result);
	 
	 
	 // Example_2
	   int person_age=15;
	   String vote =(person_age>=18) ? "Eligible" : "Not Eligible" ;
	   
	   System.out.println("Lets See He is a Voter or Not"+"  "+vote);
	   
	   int x=(1==1) ? 100 :200;
	   System.out.println(x);

	}

}
