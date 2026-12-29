package pratice;

class Car {
    String brand;
    String model;
    String color;
    double price;

    void displayCarDetails() {
        System.out.println("Car Details");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
    }

}

public class q10 {
    public static void main(String[] args) {
        Car c = new Car();
        c.brand = "Audi";
        c.model = "R8";
        c.color = "black";
        c.price = 300000;
        c.displayCarDetails();
    }
}
