package MethodsandConstructors;

public class UserDefinedMethodsMain {

	public static void main(String[] args)
	{
		UserDefinedMethods udm = new UserDefinedMethods();
		udm.m3("Takes parameters, No return value");
		int t=udm.sum(10, 5);
		System.out.println(t);

	}

}
