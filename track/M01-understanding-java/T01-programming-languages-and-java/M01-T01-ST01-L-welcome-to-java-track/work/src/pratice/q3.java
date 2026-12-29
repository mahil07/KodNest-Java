package pratice;

class Employee {
    int emp_id;
    String name;
    double monthly_salary;

    double salaryCal() {
        double annual = monthly_salary * 12;
        return annual;
    }
}

public class q3 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.emp_id = 101;
        emp.name = "Raja";
        emp.monthly_salary = 20000.00;
        double annual = emp.salaryCal();
        System.out.println("Annual salary: " + annual);
    }
}
