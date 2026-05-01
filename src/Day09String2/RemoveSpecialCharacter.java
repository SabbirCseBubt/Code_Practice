package Day09String2;

public class RemoveSpecialCharacter {

	public static void main(String[] args) 
	{
		String s="wel&&^^())*come";
        String clean=s.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(clean);
	}

}
