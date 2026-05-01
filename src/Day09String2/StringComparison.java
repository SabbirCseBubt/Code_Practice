package Day09String2;

public class StringComparison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//case 1 no change in == equals to
		String s1="Welcome";
		String s2="Welcome";
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		
		//case 2 Yes There is a Change change in == equals to
		
		String s3=new String("Welcome");
		String s4=new String("Welcome");
		System.out.println(s3==s4);  //to compare objects
		System.out.println(s3.equals(s4)); // to compare values of objects

	}

}
