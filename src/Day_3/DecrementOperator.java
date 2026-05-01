package Day_3;

public class DecrementOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a =100;
		a=a-1;
		System.out.println(a);
		
		//post decrement
		int b=200;
		int res=b--;
		System.out.println(res);
		System.out.println(b);
		
	     // pre-decrement
		int c=200;
		
		int res1=--c;
		System.out.println(res1);
		System.out.println(c);

	}

}
