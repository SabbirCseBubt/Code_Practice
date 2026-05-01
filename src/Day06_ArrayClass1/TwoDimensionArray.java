package Day06_ArrayClass1;

public class TwoDimensionArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declaration
		
		//appraoch 1
		
		int a [] [] = new int [3] [2];
		
		//adding values
		
		a [0] [0] = 10;
		a [0] [1]=20;
		 a [1] [0] =30;
		 a [1] [1] =40;
			
		 a [2] [0] =50;
			
		 a [2] [1] =60;
		 
//		 System.out.println(a.length);
//		 System.out.println(a[0].length);
//		 
//		 for(int r =0 ; r<3; r++) 
//		 {
//			 for(int c =0; c<2; c++) 
//			 {
//				 System.out.println(a[r][c]);
//				 
//			 }
//		 }
//		 
		 
		 int b[] []= {
				      {10,50,90,130,170},
		              {20,60,10,140,180},
		              {30,70,110,150,190},
		              {40,80,120,160,200}
		              
		 };
		 System.out.println(b.length);
		 System.out.println(b[0].length);
		 
		 for (int p=0 ; p<b.length;p++) 
		 {
			 System.out.println();
			 for(int q=0; q<b[0].length;q++) 
			 {
				 
				 System.out.print(" " +b[p][q]);
				 
			 }
			 
		 }
		 
		 //enhanced for loop
		 int c[] []= {
			      {10,50,90,130,170},
	              {20,60,10,140,180},
	              {30,70,110,150,190},
	              {40,80,120,160,200}
	              
	 };
			for (int row []: c) 
			{
				for(int value: row) 
				{
					System.out.println(value + " ");
				}
				
				System.out.println();
				
			}
		
	}

}
