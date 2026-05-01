package Day07ArrayClass2;

import java.util.Arrays;

public class FindLargestLowest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= {1,30,6,5,2,100};
//		System.out.println("Before Sorting");
//		System.out.println(Arrays.toString(a));
		
		Arrays.sort(a);
//		System.out.println(Arrays.toString(a));
//		System.out.println(a.length);
		int min=a[0];
		int max =a[a.length-1];
		System.out.println("Min Number in this Array"+" "+ min);
		System.out.println("Maximum Number in This Array"+" "+ max);
	}

}
