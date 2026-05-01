package Day08StringPart1;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) 
	{
		
		//declaration
	  //	String s="welcome";
	//	String s = new String("welcome");
		//System.out.println(s);
		
		//length of a string
		String s ="welcome";
		System.out.println(s.length());

		
		//concat ()=> join String
		
		String s1=" welcome To ";
		String s2=" Java";
		String s3= " Programming";
		
		System.out.println(s1+s2);
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println("Hello".concat("Sabbir"));
		
		
		//Trim - remove spaces right right and left side
		String s5="             welcome   ";
		System.out.println("Before trimming" + s5.length());
		String s4=s5.trim();
		System.out.println(" After trimming " +s4.length());
		
		//chatAt() - returns a char based on index
		// index starts from 0
		String s6="Welcome1";
		System.out.println(s6.charAt(3));
		System.out.println(s6.charAt(5));
		
		//contains() - returns true/false
        
		//check a string a is part of the main string
		
		System.out.println(s6.contains("Wel"));
		System.out.println(s6.contains("ome1"));
		System.out.println(s6.contains("Ome1"));
		
		//Equals (), equalsIgnorecase() - compare 2 strings
		s1="welcome";
		s2="welcome";
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals("Welcome"));
		
		
		//replace a single char and sequence a chartacter ina string
		
		String s7="welcome o selenium java python python";
		System.out.println(s7.replace('e', 'x'));
		System.out.println(s7.replace("pyhtom", "c#"));
		
		//substring - extract  substring from the main string
		
		String s8="welcome o selenium java programming";
		System.out.println(s8.substring(2,8));
		
		// to UpperCase() toLowerCase
		String s9="Welcome Home";
		System.out.println(s9.toLowerCase());
		System.out.println(s9.toUpperCase());
		
		//split() - split/divide the string in ti multiple parts based on delimeter
		
		//Ex1() -split/divide the string into multiple parts
		String s11="abc@xyz";
		String a []=s11.split("@");
		
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		//ex2 () //replace 
		
		String amount="$15,20,30";
		amount =amount.replace("$", "");
		System.out.println(amount);
		amount=amount.replace(",", "");
		System.out.println(amount);
		
		//ex3 
		String s12="abc,123@xyz";
		String a2[]=s12.split(",");
		System.out.println(a2[0]);
		System.out.println(a2[1]);
		String a3[]=a2[1].split("@");
		System.out.println(a3[0]);
		System.out.println(a3[1]);
		
		//Ex 5
		String s13="abc 123 xyz ";
		
		String a15[]=s13.split(" ");
		System.out.println(Arrays.toString(a15));
		
		
		
		
		
		
	}

}
