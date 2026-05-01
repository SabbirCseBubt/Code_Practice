package Day09String2;

public class ReverseString {

	public static void main(String[] args) {

   String s="welcome";
   String reverse="";
   
   for(int i=s.length()-1;i>= 0;i--) 
   {
	   reverse=reverse+s.charAt(i);
   }
   
   System.out.println(reverse);
   
   
   
   String s2="wlcomee";
   String rev="";
   char arr[]=s2.toCharArray();
   for(int j= arr.length-1;j>=0;j--) 
   {
	   rev=rev+arr[j];
   }
   
   System.out.println(rev);
   
	}

}
