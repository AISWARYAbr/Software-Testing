package first_java_program;

abstract class Animal {

	abstract void sound();
}

class dog extends Animal{
 void sound()
 {
	 System.out.println("Bark");
 }
}

class cat extends Animal{
	void sound() {
		System.out.println("Meow");
	}
}

public class Main{
	
	public static void main(String[] args) {
		Animal a;
		a = new dog();
		a.sound();
		
		a= new cat();
		a.sound();

}
}
