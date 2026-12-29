package pratice;

class BankAccount {
    String name;
    int ac_no;
    double bal;

    void display() {
        System.out.println("Account Information");
        System.out.println("Account holder name: " + name);
        System.out.println("Account number: " + ac_no);
        System.out.println("Current balance:" + bal);
    }
}

public class q2 {
    public static void main(String[] args) {
        BankAccount bank = new BankAccount();
        bank.name = "Raja";
        bank.ac_no = 1234;
        bank.bal = 1838.3;
        bank.display();
    }
}
