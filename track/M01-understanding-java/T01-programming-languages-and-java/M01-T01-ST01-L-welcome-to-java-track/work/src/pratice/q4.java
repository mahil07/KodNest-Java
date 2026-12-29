package pratice;

class Mobile {
    String brand;
    String modelName;
    double price;

    void displayMobileDeatils() {
        System.out.println("Mobile details:");
        System.out.println("Brand:" + brand);
        System.out.println("Model Name: " + modelName);
        System.out.println("Price: " + price);
    }
}

public class q4 {
    public static void main(String[] args) {
        Mobile mb = new Mobile();
        mb.brand = "Realme";
        mb.modelName = "15 pro";
        mb.price = 30000.00;
        mb.displayMobileDeatils();
    }

}
