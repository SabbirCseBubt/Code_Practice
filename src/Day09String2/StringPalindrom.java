package Day09String2;

public class StringPalindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="MADAM";
		String reverse="";
		for(int i=s.length()-1;i>=0;i--) 
		{
			reverse=reverse+s.charAt(i);
			
		}
		
	//	System.out.println(reverse);
		
		if(reverse.equals(s)) 
		{
			System.out.println(s+" "+ "Is A Palindrom String");
			
		}
		
		else 
			System.out.println(s+" "+ "Is Not a Palindrom String");

	}

}
