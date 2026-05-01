package Day09String2;

public class CountCharacterOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "Java Programming Java oops";
		int totalcount=s.length();
		
		int totalcount_afterremove=s.replace("J", "").length();
		int count=totalcount-totalcount_afterremove;
		
		System.out.println("Number of Occurance of a is "+ count);

	}

}
