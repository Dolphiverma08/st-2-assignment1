import java.util.Scanner;

class Movie {
    String title, director;
    int year;
    double rating;
    Movie prev, next;
    Movie(String t, String d, int y, double r){ title=t; director=d; year=y; rating=r; prev=next=null; }
}

public class MovieManager {
    private Movie head, tail;
    private Scanner sc = new Scanner(System.in);

    private Movie createMovieFromInput() {
        System.out.print("Title: "); String t=sc.nextLine();
        System.out.print("Director: "); String d=sc.nextLine();
        System.out.print("Year: "); int y=sc.nextInt(); sc.nextLine();
        System.out.print("Rating (0.0-10.0): "); double r=sc.nextDouble(); sc.nextLine();
        return new Movie(t,d,y,r);
    }

    public void addBeginning(){
        Movie node = createMovieFromInput();
        if(head==null){ head=tail=node; System.out.println("Added as only movie."); return; }
        node.next=head; head.prev=node; head=node;
        System.out.println("Added at beginning.");
    }

    public void addEnd(){
        Movie node = createMovieFromInput();
        if(tail==null){ head=tail=node; System.out.println("Added as only movie."); return; }
        tail.next=node; node.prev=tail; tail=node;
        System.out.println("Added at end.");
    }

    public void addAtPosition(){
        System.out.print("Position (1-based): "); int pos=sc.nextInt(); sc.nextLine();
        if(pos<=0){ System.out.println("Invalid"); return; }
        Movie node = createMovieFromInput();
        if(pos==1){ addBeginning(); return; }
        Movie cur=head; int i=1;
        while(cur!=null && i<pos-1){ cur=cur.next; i++; }
        if(cur==null){ System.out.println("Position out of range; adding at end."); addEnd(); return; }
        Movie nxt=cur.next;
        cur.next=node; node.prev=cur;
        node.next=nxt;
        if(nxt!=null) nxt.prev=node;
        else tail=node;
        System.out.println("Inserted at position "+pos);
    }

    public void removeByTitle(){
        System.out.print("Title to remove: "); String t=sc.nextLine();
        Movie cur=head;
        while(cur!=null && !cur.title.equalsIgnoreCase(t)) cur=cur.next;
        if(cur==null){ System.out.println("Not found."); return; }
        if(cur.prev!=null) cur.prev.next = cur.next; else head = cur.next;
        if(cur.next!=null) cur.next.prev = cur.prev; else tail = cur.prev;
        System.out.println("Removed: "+cur.title);
    }

    public void searchByDirectorOrRating(){
        System.out.println("Search by: 1) Director 2) Rating");
        int ch=sc.nextInt(); sc.nextLine();
        if(ch==1){
            System.out.print("Director: "); String d=sc.nextLine();
            Movie cur=head; boolean found=false;
            while(cur!=null){ if(cur.director.equalsIgnoreCase(d)){ System.out.println(cur.title+" | "+cur.year+" | "+cur.rating); found=true; } cur=cur.next; }
            if(!found) System.out.println("No movies by that director.");
        } else {
            System.out.print("Rating to match: "); double r=sc.nextDouble(); sc.nextLine();
            Movie cur=head; boolean found=false;
            while(cur!=null){ if(cur.rating==r){ System.out.println(cur.title+" | "+cur.director+" | "+cur.year); found=true; } cur=cur.next; }
            if(!found) System.out.println("No movies with that rating.");
        }
    }

    public void displayForward(){
        if(head==null){ System.out.println("No movies."); return; }
        Movie cur=head;
        System.out.println("Movies (forward):");
        while(cur!=null){ System.out.println(cur.title+" | "+cur.director+" | "+cur.year+" | "+cur.rating); cur=cur.next; }
    }

    public void displayReverse(){
        if(tail==null){ System.out.println("No movies."); return; }
        Movie cur=tail;
        System.out.println("Movies (reverse):");
        while(cur!=null){ System.out.println(cur.title+" | "+cur.director+" | "+cur.year+" | "+cur.rating); cur=cur.prev; }
    }

    public void updateRating(){
        System.out.print("Enter movie title to update rating: "); String t=sc.nextLine();
        Movie cur=head;
        while(cur!=null && !cur.title.equalsIgnoreCase(t)) cur=cur.next;
        if(cur==null){ System.out.println("Not found."); return; }
        System.out.print("New rating: "); double r=sc.nextDouble(); sc.nextLine();
        cur.rating = r; System.out.println("Rating updated.");
    }

    public void menu(){
        while(true){
            System.out.println("\n--- Movie Manager ---");
            System.out.println("1.Add Beginning 2.Add End 3.Add Position 4.Remove by Title 5.Search 6.Display Forward 7.Display Reverse 8.Update Rating 9.Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: addBeginning(); break;
                case 2: addEnd(); break;
                case 3: addAtPosition(); break;
                case 4: removeByTitle(); break;
                case 5: searchByDirectorOrRating(); break;
                case 6: displayForward(); break;
                case 7: displayReverse(); break;
                case 8: updateRating(); break;
                case 9: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new MovieManager().menu(); }
}
