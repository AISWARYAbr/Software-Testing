package first_java_program;

import java.util.Scanner;

public class nestedif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks;
		try (Scanner input = new Scanner(System.in)) {
			System.out.println("Please enter the mark");
			marks=input.nextInt();
		}
		if (marks>90) {
			System.out.println("Grade A");
		}
		else if(marks>80) {
			System.out.println("Grade B");
		}
		else if(marks>70) {
			System.out.println("Grade C");
		}
		else if(marks>60) {
			System.out.println("Grade D");
		}
		else if(marks>50) {
			System.out.println("Grade E");
		}
		else if(marks<50) {
			System.out.println("Failed");
		}
	}

}
