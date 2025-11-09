import java.util.Scanner;
import java.time.LocalDate;

class Task {
    int id;
    String name;
    int priority;
    String dueDate; // use YYYY-MM-DD
    Task next;
    Task(int id, String name, int priority, String dueDate){ this.id=id; this.name=name; this.priority=priority; this.dueDate=dueDate; next=null; }
}

public class TaskScheduler {
    private Task tail; // tail.next is head
    private Scanner sc = new Scanner(System.in);

    private Task inputTask(){
        System.out.print("Task ID: "); int id=sc.nextInt(); sc.nextLine();
        System.out.print("Task Name: "); String n=sc.nextLine();
        System.out.print("Priority (int): "); int p=sc.nextInt(); sc.nextLine();
        System.out.print("Due Date (YYYY-MM-DD): "); String d=sc.nextLine();
        return new Task(id,n,p,d);
    }

    private boolean isEmpty(){ return tail==null; }
    public void addBeginning(){
        Task node = inputTask();
        if(isEmpty()){ tail = node; tail.next = tail; System.out.println("Added as only task."); return; }
        node.next = tail.next;
        tail.next = node;
        System.out.println("Added at beginning.");
    }

    public void addEnd(){
        Task node = inputTask();
        if(isEmpty()){ tail = node; tail.next = tail; System.out.println("Added as only task."); return; }
        node.next = tail.next;
        tail.next = node;
        tail = node;
        System.out.println("Added at end.");
    }

    public void addAtPosition(){
        System.out.print("Position (1-based): "); int pos=sc.nextInt(); sc.nextLine();
        if(pos<=0) { System.out.println("Invalid"); return; }
        if(isEmpty() && pos>1){ System.out.println("List empty; adding as only task."); addEnd(); return; }
        if(pos==1){ addBeginning(); return;}
        Task node = inputTask();
        Task cur = tail.next; int i=1;
        while(i<pos-1 && cur!=tail){ cur = cur.next; i++; }
        node.next = cur.next;
        cur.next = node;
        if(cur==tail) tail = node;
        System.out.println("Inserted at position "+pos);
    }

    public void removeById(){
        System.out.print("Task ID to remove: "); int id=sc.nextInt(); sc.nextLine();
        if(isEmpty()){ System.out.println("Empty."); return; }
        Task head = tail.next;
        if(head.id == id){
            if(head==tail){ tail=null; System.out.println("Removed only task."); return; }
            tail.next = head.next;
            System.out.println("Removed head.");
            return;
        }
        Task cur = head;
        while(cur.next!=head && cur.next.id!=id) cur = cur.next;
        if(cur.next==head){ System.out.println("Not found."); return; }
        if(cur.next==tail) tail = cur;
        cur.next = cur.next.next;
        System.out.println("Removed id "+id);
    }

    public void viewCurrentAndMove(){
        if(isEmpty()){ System.out.println("Empty."); return; }
        Task head = tail.next;
        System.out.println("Current task -> ID:"+head.id+" Name:"+head.name+" Priority:"+head.priority+" Due:"+head.dueDate);
        System.out.print("Move to next? (y/n): ");
        String ans = sc.nextLine();
        if(ans.equalsIgnoreCase("y")) tail = tail.next; // moving head forward: new head becomes old head.next -> update tail to old head so tail.next is new head
    }

    public void displayAll(){
        if(isEmpty()){ System.out.println("No tasks."); return; }
        Task cur = tail.next;
        System.out.println("Tasks (starting from head):");
        do {
            System.out.println("ID:"+cur.id+" Name:"+cur.name+" Pri:"+cur.priority+" Due:"+cur.dueDate);
            cur = cur.next;
        } while(cur!=tail.next);
    }

    public void searchByPriority(){
        System.out.print("Priority to search: "); int p=sc.nextInt(); sc.nextLine();
        if(isEmpty()){ System.out.println("Empty."); return; }
        Task cur = tail.next; boolean found=false;
        do {
            if(cur.priority==p){ System.out.println("ID:"+cur.id+" Name:"+cur.name+" Due:"+cur.dueDate); found=true; }
            cur = cur.next;
        } while(cur!=tail.next);
        if(!found) System.out.println("No tasks with that priority.");
    }

    public void menu(){
        while(true){
            System.out.println("\n--- Task Scheduler (Circular) ---");
            System.out.println("1.Add Beginning 2.Add End 3.Add Position 4.Remove by ID 5.View Current & Move 6.Display All 7.Search by Priority 8.Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: addBeginning(); break;
                case 2: addEnd(); break;
                case 3: addAtPosition(); break;
                case 4: removeById(); break;
                case 5: viewCurrentAndMove(); break;
                case 6: displayAll(); break;
                case 7: searchByPriority(); break;
                case 8: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new TaskScheduler().menu(); }
}
