package InvertedTriangle;

public class InvertedTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int row=10;
		int col=10;
		
		for(int i=1; i<=10; i++) 
		{
			
			for(int j=10; j>=i; j--) 
			{
				System.out.print("*");
				
			}
			
			System.out.println();
			
		}

	}

}
