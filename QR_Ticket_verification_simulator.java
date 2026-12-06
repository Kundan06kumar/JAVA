import java.util.HashSet;

public class TicketVerification {
    public static void main(String[] args) {
        HashSet<String> usedTickets = new HashSet<>();

        String ticket = "TKT1025";

        if (usedTickets.add(ticket)) {
            System.out.println("Ticket Verified!");
        } else {
            System.out.println("Ticket Already Used!");
        }

        if (usedTickets.add(ticket)) {
            System.out.println("Ticket Verified!");
        } else {
            System.out.println("Duplicate Entry Detected!");
        }
    }
}
