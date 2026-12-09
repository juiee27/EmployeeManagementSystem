

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeOperation {

    // Add employee method
    public static void addEmployee(ArrayList<Employee> empList,
                                   Scanner sc) {

        System.out.println("Enter employee ID:");
        int id = sc.nextInt();
        sc.nextLine();

        // Check duplicate employee ID
        for (Employee e : empList) {
            if (e.getId() == id) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }

        System.out.println("Enter employee name:");
        String name = sc.nextLine();

        System.out.println("Enter employee phone:");
        String phone = sc.nextLine();

        System.out.println("Enter employee email:");
        String email = sc.nextLine();

        // Create contact object
        EmployeeContact contact =
                new EmployeeContact(phone, email);

        // Create employee object
        Employee emp = new Employee(id, name, contact);

        // Add employee to ArrayList
        empList.add(emp);

        System.out.println("Employee added successfully!");
    }

    // Find employee method
    public static void findEmployee(ArrayList<Employee> empList,
                                    Scanner sc) {

        System.out.println("Enter employee ID to search:");
        int id = sc.nextInt();

        for (Employee e : empList) {

            if (e.getId() == id) {

                System.out.println("Employee Found!");
                e.displayEmployee();
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    // Remove employee method
    public static void removeEmployee(ArrayList<Employee> empList,
                                      Scanner sc) {

        System.out.println("Enter employee ID to remove:");
        int id = sc.nextInt();

        for (int i = 0; i < empList.size(); i++) {

            if (empList.get(i).getId() == id) {

                empList.remove(i);

                System.out.println("Employee removed successfully!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }
}