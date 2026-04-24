import java.util.Scanner;

public class StudentRegistration {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declare variables
        String name;
        int age;
        String course;

        // Take input
        System.out.println("=== Student Registration ===");

        System.out.print("Enter student name: ");
        name = input.nextLine();

        System.out.print("Enter age: ");
        age = input.nextInt();
        input.nextLine(); // clear buffer

        System.out.print("Enter course: ");
        course = input.nextLine();

        // Display output
        System.out.println("\n--- Registered Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);

        input.close();
    }
}
