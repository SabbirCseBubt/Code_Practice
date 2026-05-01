package Day07ArrayClass2;

import java.util.Arrays;

public class SortingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		int a []= {10,5,6,1,30,7};
		System.out.println("Before Sorting");
		for(int x: a) 
		{
			System.out.println(x);
			
		}
		
		
		System.out.println("After Sorting");
		
		
		
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));

	}

}
