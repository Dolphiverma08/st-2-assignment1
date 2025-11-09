import java.util.Scanner;

class Book {
    String title, author, genre;
    int id;
    boolean available;
    Book prev, next;
    Book(int id, String title, String author, String genre, boolean available){
        this.id=id; this.title=title; this.author=author; this.genre=genre; this.available=available; prev=next=null;
    }
}

public class LibraryManager {
    private Book head, tail;
    private Scanner sc = new Scanner(System.in);

    private Book readBook(){
        System.out.print("Book ID: "); int id=sc.nextInt(); sc.nextLine();
        System.out.print("Title: "); String t=sc.nextLine();
        System.out.print("Author: "); String a=sc.nextLine();
        System.out.print("Genre: "); String g=sc.nextLine();
        System.out.print("Available (true/false): "); boolean av=sc.nextBoolean(); sc.nextLine();
        return new Book(id,t,a,g,av);
    }

    public void addBeginning(){ Book b=readBook(); if(head==null){ head=tail=b; System.out.println("Added as only book."); return; } b.next=head; head.prev=b; head=b; System.out.println("Added at beginning."); }
    public void addEnd(){ Book b=readBook(); if(tail==null){ head=tail=b; System.out.println("Added as only book."); return; } tail.next=b; b.prev=tail; tail=b; System.out.println("Added at end."); }
    public void addAtPosition(){ System.out.print("Position: "); int pos=sc.nextInt(); sc.nextLine(); if(pos<=0){ System.out.println("Invalid"); return; } if(pos==1){ addBeginning(); return; } Book b=readBook(); Book cur=head; int i=1; while(cur!=null && i<pos-1){ cur=cur.next; i++; } if(cur==null){ System.out.println("Position out of range; added at end."); addEndFromBook(b); } else { Book nxt=cur.next; cur.next=b; b.prev=cur; b.next=nxt; if(nxt!=null) nxt.prev=b; else tail=b; System.out.println("Inserted at "+pos); } }
    private void addEndFromBook(Book b){ if(head==null){ head=tail=b; System.out.println("Added as only book."); return;} tail.next=b; b.prev=tail; tail=b; System.out.println("Added at end."); }

    public void removeById(){ System.out.print("Book ID to remove: "); int id=sc.nextInt(); sc.nextLine(); Book cur=head; while(cur!=null && cur.id!=id) cur=cur.next; if(cur==null){ System.out.println("Not found"); return; } if(cur.prev!=null) cur.prev.next=cur.next; else head=cur.next; if(cur.next!=null) cur.next.prev=cur.prev; else tail=cur.prev; System.out.println("Removed book ID "+id); }

    public void searchByTitleOrAuthor(){ System.out.println("1.By Title 2.By Author"); int c=sc.nextInt(); sc.nextLine(); if(c==1){ System.out.print("Title: "); String t=sc.nextLine(); Book cur=head; boolean found=false; while(cur!=null){ if(cur.title.equalsIgnoreCase(t)){ displayBook(cur); found=true; } cur=cur.next; } if(!found) System.out.println("Not found"); } else { System.out.print("Author: "); String a=sc.nextLine(); Book cur=head; boolean found=false; while(cur!=null){ if(cur.author.equalsIgnoreCase(a)){ displayBook(cur); found=true; } cur=cur.next; } if(!found) System.out.println("Not found"); } }

    public void updateAvailability(){ System.out.print("Book ID to update availability: "); int id=sc.nextInt(); sc.nextLine(); Book cur=head; while(cur!=null && cur.id!=id) cur=cur.next; if(cur==null){ System.out.println("Not found"); return; } System.out.print("Available? (true/false): "); boolean av=sc.nextBoolean(); sc.nextLine(); cur.available=av; System.out.println("Updated."); }

    public void displayForward(){ if(head==null){ System.out.println("No books"); return; } Book cur=head; System.out.println("Books (forward):"); while(cur!=null){ displayBook(cur); cur=cur.next; } }

    public void displayReverse(){ if(tail==null){ System.out.println("No books"); return; } Book cur=tail; System.out.println("Books (reverse):"); while(cur!=null){ displayBook(cur); cur=cur.prev; } }

    private void displayBook(Book b){ System.out.println("ID:"+b.id+" Title:"+b.title+" Author:"+b.author+" Genre:"+b.genre+" Available:"+b.available); }

    public void countBooks(){ int cnt=0; Book cur=head; while(cur!=null){ cnt++; cur=cur.next; } System.out.println("Total books: "+cnt); }

    public void menu(){
        while(true){
            System.out.println("\n--- Library Manager ---");
            System.out.println("1.Add Beg 2.Add End 3.Add Pos 4.Remove by ID 5.Search 6.Update Availability 7.Display Fwd 8.Display Rev 9.Count 10.Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: addBeginning(); break;
                case 2: addEnd(); break;
                case 3: addAtPosition(); break;
                case 4: removeById(); break;
                case 5: searchByTitleOrAuthor(); break;
                case 6: updateAvailability(); break;
                case 7: displayForward(); break;
                case 8: displayReverse(); break;
                case 9: countBooks(); break;
                case 10: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new LibraryManager().menu(); }
}
