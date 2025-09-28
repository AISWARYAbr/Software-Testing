package first_java_program;

public class Car {
	String colour;
	String model;
	void drive() {
		System.out.println(colour +" "+model+" car is driving");
	}

	public static void main(String[] args) {
		Car Car1 = new Car();
		Car1.colour= "Red";
		Car1.model="Renault";
		Car1.drive();
		
		
		Car Car2 = new Car();
		Car2.colour= "Blue";
		Car2.model="MG Hector";
		Car2.drive();
		
	}

}
