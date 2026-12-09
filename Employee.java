

public class Employee {

    // Data members
    private int id;
    private String name;
    private EmployeeContact contact;

    // Constructor
    public Employee(int id, String name,
                    EmployeeContact contact) {

        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public EmployeeContact getContact() {
        return contact;
    }

    // Display employee details
    public void displayEmployee() {

        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Phone: " + contact.getPhone());
        System.out.println("Email: " + contact.getEmail());

        System.out.println("--------------------------");
    }
}