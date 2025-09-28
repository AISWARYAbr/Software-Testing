package first_java_program;

class vehicle{
		void start() {
			System.out.println("Vehicle starts");
		}
	}
	
class car extends vehicle{
		void drive() {
			System.out.println("Car is driving");
		}

public class Main_new{
	public static void main(String[] args) {
		car c = new car();
		c.drive();

	}

 }
}
