

public class EmployeeContact {

    // Data members
    private String phone;
    private String email;

    // Default constructor
    public EmployeeContact() {
    }

    // Parameterized constructor
    public EmployeeContact(String phone, String email) {
        this.phone = phone;
        this.email = email;
    }

    // Getter and Setter methods
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}