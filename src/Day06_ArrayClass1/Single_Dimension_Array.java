package Day06_ArrayClass1;

import java.util.Arrays;

public class Single_Dimension_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declaring array
		 
		//approch 1
		 int a []= new int [5];
		 
		 //adding values to  an array
		 a[0]=10;
		 a[1]=15;
		 a[2]=20;
		 a[3]=25;
		 a[4]=30;
		
		// approach2 : declaration +adding values into an array
		 
		 int b []= {10,20,30,40,50};
		
		 // find size of an array
		 System.out.println(b.length);
		 
		 //read single value from a array
		 System.out.println (b[0]);
		 
		 // read multiple values from an array
		 System.out.println(Arrays.toString(a));
		 
		 //normal for loop
		 for(int i=0;i<a.length; i++) 
		 {
			 
			 System.out.println(a[i]);
			 
		 }
		 
		 
		 //enhanced for loop 
		 
		 for (int x : a) 
		 {
			 
			 System.out.println(x);
		 }
		 
		 

	}

}
