package Day07ArrayClass2;

public class FindMissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a []= {1,2,4,5,6};
		
		//System.out.print(range);
		int sum=0;
		int sum2=0;
		
//		System.out.println(a[0]);
//		System.out.println(a[4]);
		
		for(int i=0; i<a.length;i++) 
		{
			sum=sum+a[i];
			
		}
		
		System.out.println(sum);
		int startange=a[0];
		int endrange=a[4];
		
		for(int j=startange ; j<=endrange;j++) 
		{
			sum2=sum2+j;
			
		}
		
		System.out.println(sum2);
		int missing_number=sum2-sum;
		System.out.println(missing_number);

	}
	
	

}
