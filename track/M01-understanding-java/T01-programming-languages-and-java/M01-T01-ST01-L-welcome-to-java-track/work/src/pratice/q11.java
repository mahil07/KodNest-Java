package pratice;

class Customer {
    String name;
    String email;
    long phone;

    void setDetails(String name, String email, long phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    void displayDetails() {
        System.out.println("Customer details");
        System.out.println("Name:" + name);
        System.out.println("email: " + email);
        System.out.println("Phone: " + phone);
    }
}

public class q11 {
    public static void main(String[] args) {
        Customer c = new Customer();
        c.setDetails("Raja", "raja123@gmail.com", 1234567890);
        c.displayDetails();
    }
}
