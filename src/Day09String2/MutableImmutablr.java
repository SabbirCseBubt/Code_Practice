package Day09String2;

import java.util.Arrays;

public class MutableImmutablr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		///mutable -can change
		int a []= {20,10,5,30,50};
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		
		//immutable
		String s2= new String("welcome");
		System.out.println(s2);
		s2.concat(" To Java");
		System.out.println(s2);
		
		//StringBuffer -Mutable
		StringBuffer b=new StringBuffer("Sabbir");
		b.append("How Are You");
		System.out.println(b);
		
		//StringBuilder Mutable
		StringBuilder c=new StringBuilder("Syed");
		c.append(" Not Good");
		System.out.println(c);
		

	}

}
