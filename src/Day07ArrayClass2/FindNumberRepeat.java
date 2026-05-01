package Day07ArrayClass2;

public class FindNumberRepeat {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,1,6,7,8,1};
		int repeat=0;
		
		for(int i=0 ; i<a.length; i++) 
		{
			for(int j=i+1; j<a.length; j++) 
			{
				if(a[i]==a[j]) 
				
				{
					
					System.out.println("Repeated number: " + a[i]);
					repeat++;
					
					 
					
				
					
					
					
				}
				
				
				
				
			}
			
			
			
		}
		
		
		
		System.out.println(repeat);
		
		if(repeat==0) 
		{
			
			System.out.println("No Number is repeated");
		}
			
			
		

	}

}
