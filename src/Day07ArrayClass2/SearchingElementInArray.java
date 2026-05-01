package Day07ArrayClass2;

public class SearchingElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= {10 ,20,30,40,50,60,70,80,90,100};
		int searchelemt=200;
		boolean found=false;
		for(int i =0; i<a.length; i++) 
		{
			if(a[i]==(searchelemt)) 
			{
				
				System.out.println("Number is present"+ found);
				found=true;
				break;
				
			}
			
		}
		if(found==false)
		{
			System.out.println("Number not found");
			
		}
		
		

	}

}
