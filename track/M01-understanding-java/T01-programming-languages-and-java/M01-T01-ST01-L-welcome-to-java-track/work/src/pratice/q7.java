package pratice;

class Product {
    String pname;
    int pid;
    double price;
    int quantity;

    void totalPrice() {
        double total = price * quantity;
        System.out.println("Total price: " + total);
    }
}

public class q7 {
    public static void main(String[] args) {
        Product p = new Product();
        p.pname = "Soda";
        p.pid = 101;
        p.price = 50.00;
        p.quantity = 4;
        p.totalPrice();
    }

}
