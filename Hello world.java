import java.util.Scanner;

public class Hello World {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner object

        System.out.println("Hello, World!");
        System.out.print("Enter your name: ");
        
        String name = scanner.nextLine(); // Read user input
        System.out.println("Hello, " + name + "! Welcome to Java.");
        
        scanner.close(); // Close the scanner
    }
}
