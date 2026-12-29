package pratice;

class movieTicket {
    String movie_name;
    String cust_name;
    int no_of_tickets;
    double ticket_price;

    double totalPrice() {
        return ticket_price * no_of_tickets;
    }

}

public class q6 {
    public static void main(String[] args) {
        movieTicket mt = new movieTicket();
        mt.movie_name = "Godzilla -0";
        mt.cust_name = "Raja";
        mt.no_of_tickets = 4;
        mt.ticket_price = 350.00;
        double total = mt.totalPrice();
        System.out.println("Total ticket price: " + total);
    }
}
