1


import java.util.ArrayList;
import java.util.Scanner;

public class Execution {

    public static void main(String[] args) {

        // Welcome message
        System.out.println("----- Welcome to EMS -----");

        // Create ArrayList
        ArrayList<Employee> empList = new ArrayList<Employee>();

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        String choice;

        // Menu loop
        while (true) {

            System.out.println("\n1. Add Employee");
            System.out.println("2. Find Employee");
            System.out.println("3. Remove Employee");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            choice = sc.next();

            // Exit condition
            if (choice.equalsIgnoreCase("4") ||
                choice.equalsIgnoreCase("q")) {

                System.out.println("Exiting from the system. Goodbye!");
                break;
            }

            // Switch case
            switch (choice) {

                case "1":
                    EmployeeOperation.addEmployee(empList, sc);
                    break;

                case "2":
                    EmployeeOperation.findEmployee(empList, sc);
                    break;

                case "3":
                    EmployeeOperation.removeEmployee(empList, sc);
                    break;

                default:
                    System.out.println("Invalid choice! Select 1 to 4.");
                    break;
            }
        }

        // Close Scanner
        sc.close();
    }
}