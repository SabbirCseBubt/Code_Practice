package Day07ArrayClass2;

import java.util.Arrays;

public class Bubble_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= {3,1,5,4,7,2};
		System.out.println("Before Sorting" +Arrays.toString(a));
		int temp=0;
		
		for (int i=0; i<a.length-1;i++)  //for passes
		{
			for(int j=0;j<a.length-1;j++) // iteration
			{
				if(a[j]>a[j+1]) 
				{
					temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					
				}
				
				
			}
			
		}
		
		System.out.println("Before Sorting" +Arrays.toString(a));
		
		
		

	}

}
