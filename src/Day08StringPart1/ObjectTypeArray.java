package Day08StringPart1;

public class ObjectTypeArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Object a[]= new Object[5];
		a[0]=100;
		a[1]="Welcome";
		a[2]='A';
		a[3]=true;
		a[4]=10.5;
		for(Object x: a)
		{
			
		System.out.println(x);	
			
		}

	}

}
