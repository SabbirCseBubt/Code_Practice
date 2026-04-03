package FibonacciSeries;

public class Fibo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// (0, 1, 1, 2, 3, 5, 8, 13, 21, 34, \dots\)
		int firstsum=0,secondsum=1;
		System.out.print(firstsum+" "+secondsum);
		
		int next;
		for(int i=3;i<=6;i++) 
		{
			
		  	
		  next=firstsum+secondsum;
          System.out.print(" "+next);
		  firstsum=secondsum;
		  secondsum=next;
			
			
		}

	}

}
