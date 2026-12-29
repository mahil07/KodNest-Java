package pratice;

class StudentMarks {
    String name;
    int m1;
    int m2;
    int m3;
    int total, avg;

    void cal() {
        total = m1 + m2 + m3;
        avg = total / 3;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
    }
}

public class q9 {
    public static void main(String[] args) {
        StudentMarks s = new StudentMarks();
        s.name = "Raja";
        s.m1 = 80;
        s.m2 = 95;
        s.m3 = 90;
        s.cal();
        s.display();
    }
}
