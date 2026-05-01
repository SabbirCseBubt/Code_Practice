package Polymorphism;

public class AdderObejct {

	public static void main(String[] args) {
		Adder obj = new Adder();
		obj.sum();
		obj.sum(10,20);
		obj.sum(10,20.22);
		obj.sum(11.11,10);
		obj.sum(10,20,30);

	}

}
