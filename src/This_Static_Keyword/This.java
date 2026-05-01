package This_Static_Keyword;

public class This {
	int x ,y;
	
	This(int x ,int y)
	{
		this.x=x;
		this.y=y;
		
	}
	
	void display() 
	{
		
		System.out.println(x+" "+y);
	}
	
	
	
	
	
	
	
	
	

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		This t =new This(10,20);
		t.display();

	}

}
