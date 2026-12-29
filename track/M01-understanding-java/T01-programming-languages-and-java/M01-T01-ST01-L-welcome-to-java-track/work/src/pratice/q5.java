package pratice;

class Rectangle {
    int length;
    int breadth;

    int calArea() {
        return length * breadth;
    }
}

public class q5 {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.length = 100;
        rect.breadth = 200;
        int area = rect.calArea();
        System.out.println("Area of rectangle: " + area);
    }
}
