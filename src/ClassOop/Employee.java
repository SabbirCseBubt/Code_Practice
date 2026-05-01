package ClassOop;

public class Employee {
	
	
	//variables
	int empID;
	String empName;
	String job;
	int salary;
	
	//Methods (behavior)
	void display() 
	{
		
		System.out.println(empID+" " + empName + " " +job + " " +salary);
		
	}
	

	public static void main(String[] args) 
	
	{
		// TODO Auto-generated method stub
		
		Employee emp =new Employee();
		emp.empID=101;
		emp.empName="Syed Sabbir";
		emp.job="SQA";
		emp.salary=12000;
		emp.display();
	

	}

}
