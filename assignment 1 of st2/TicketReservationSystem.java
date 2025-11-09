import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Ticket {
    int ticketId;
    String customerName;
    String movieName;
    String seatNumber;
    String bookingTime;
    Ticket next;
    Ticket(int id, String customerName, String movieName, String seatNumber){
        this.ticketId=id; this.customerName=customerName; this.movieName=movieName; this.seatNumber=seatNumber;
        this.bookingTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        next=null;
    }
}

public class TicketReservationSystem {
    private Ticket tail;
    private Scanner sc = new Scanner(System.in);

    public void addTicketEnd(){
        System.out.print("Ticket ID: "); int id=sc.nextInt(); sc.nextLine();
        System.out.print("Customer Name: "); String cn=sc.nextLine();
        System.out.print("Movie Name: "); String mn=sc.nextLine();
        System.out.print("Seat Number: "); String seat=sc.nextLine();
        Ticket t = new Ticket(id, cn, mn, seat);
        if(tail==null){ tail=t; tail.next=tail; System.out.println("Added as only ticket."); return; }
        t.next = tail.next; tail.next = t; tail = t;
        System.out.println("Ticket booked at "+t.bookingTime);
    }

    public void removeByTicketId(){
        System.out.print("Ticket ID to remove: "); int id=sc.nextInt(); sc.nextLine();
        if(tail==null){ System.out.println("Empty."); return; }
        Ticket head = tail.next;
        if(head.ticketId==id){
            if(head==tail){ tail=null; System.out.println("Removed only ticket."); return; }
            tail.next = head.next; System.out.println("Removed head ticket."); return;
        }
        Ticket cur=head;
        while(cur.next!=head && cur.next.ticketId!=id) cur=cur.next;
        if(cur.next==head){ System.out.println("Not found."); return; }
        if(cur.next==tail) tail = cur;
        cur.next = cur.next.next;
        System.out.println("Removed ticket "+id);
    }

    public void displayTickets(){
        if(tail==null){ System.out.println("No bookings."); return; }
        Ticket cur = tail.next;
        System.out.println("Current tickets:");
        do {
            System.out.println("ID:"+cur.ticketId+" Customer:"+cur.customerName+" Movie:"+cur.movieName+" Seat:"+cur.seatNumber+" Time:"+cur.bookingTime);
            cur = cur.next;
        } while(cur!=tail.next);
    }

    public void searchByCustomerOrMovie(){
        System.out.println("1.By Customer 2.By Movie");
        int ch=sc.nextInt(); sc.nextLine();
        if(tail==null){ System.out.println("No bookings."); return; }
        Ticket cur = tail.next;
        boolean found=false;
        if(ch==1){
            System.out.print("Customer Name: "); String cn=sc.nextLine();
            do { if(cur.customerName.equalsIgnoreCase(cn)){ System.out.println("ID:"+cur.ticketId+" Seat:"+cur.seatNumber+" Time:"+cur.bookingTime); found=true; } cur=cur.next; } while(cur!=tail.next);
        } else {
            System.out.print("Movie Name: "); String mn=sc.nextLine();
            do { if(cur.movieName.equalsIgnoreCase(mn)){ System.out.println("ID:"+cur.ticketId+" Customer:"+cur.customerName+" Seat:"+cur.seatNumber+" Time:"+cur.bookingTime); found=true; } cur=cur.next; } while(cur!=tail.next);
        }
        if(!found) System.out.println("No matching tickets.");
    }

    public void countTickets(){
        if(tail==null){ System.out.println("0"); return; }
        int cnt=0; Ticket cur=tail.next; do{ cnt++; cur=cur.next; } while(cur!=tail.next);
        System.out.println("Total booked tickets: "+cnt);
    }

    public void menu(){
        while(true){
            System.out.println("\n--- Ticket Reservation (Circular) ---");
            System.out.println("1.Book Ticket 2.Remove by ID 3.Display Tickets 4.Search 5.Count Tickets 6.Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: addTicketEnd(); break;
                case 2: removeByTicketId(); break;
                case 3: displayTickets(); break;
                case 4: searchByCustomerOrMovie(); break;
                case 5: countTickets(); break;
                case 6: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new TicketReservationSystem().menu(); }
}

