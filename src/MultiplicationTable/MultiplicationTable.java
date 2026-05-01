package MultiplicationTable;

public class MultiplicationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Multilication table of 5 is");
		int number=5;
		
		for(int i=1;i<=10;i++) 
		{   
			int temp=number*i;
			System.out.println("     "+number+"	X "+i+" = "+temp);
		}

	}

}
