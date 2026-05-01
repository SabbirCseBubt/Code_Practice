package Day09String2;

public class CountWordsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Welcome to Java";
		int count=1;
		for(int i=0;i<s.length()-1;i++) 
		{
			if(s.charAt(i)==' ' && (s.charAt(i+1)!=' ')) 
			{
				
				count++;
			} 
			
			
			
		}
		
			System.out.println("Number of words in a String :"+ count);

	}

}
