package pratice;

class ElectricityBill {
    String cust_name;
    int meter_no;
    int unit_consumed;

    void calBill() {
        int bill = 7 * unit_consumed;
        System.out.println("Total electricity bill: " + bill);
    }
}

public class q8 {
    public static void main(String[] args) {
        ElectricityBill eBill = new ElectricityBill();
        eBill.cust_name = "Raja";
        eBill.meter_no = 101;
        eBill.unit_consumed = 60;
        eBill.calBill();
    }
}
