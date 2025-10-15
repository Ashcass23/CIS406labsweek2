//Ashley Cassorla CIS406 Student Registration Lab//

package studentRegistration;
import java.util.Scanner;

public class StudentRegistration {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("=== Student Registration Form ===\n");
		
		//Enter last name
		System.out.print("Enter student's last name: ");
		String lastName = input.nextLine();
		
		//Enter first name
		System.out.print("Enter student's first name: ");
		String firstName = input.nextLine();
		
		//Enter year of birth
		System.out.print("Enter student's year of birth: ");
		int yearOfBirth = input.nextInt();
		
		//Concatenate first and last name for full name
		String fullName = firstName + " " + lastName;
		
		//Create password
		String password = firstName + "*" + yearOfBirth;
		
		//Display results
		System.out.println("\n=== Registration Summary ===");
		System.out.println("Welcome " + fullName + "!");
		System.out.println("Your registration is complete.");
		System.out.println("Your temporary password is " + password);
		
		input.close();
		
	}

}
