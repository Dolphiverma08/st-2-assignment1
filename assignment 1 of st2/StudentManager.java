import java.util.Scanner;

class Student {
    int roll;
    String name;
    int age;
    String grade;
    Student next;
    Student(int r, String n, int a, String g) { roll=r; name=n; age=a; grade=g; next=null; }
}

public class StudentManager {
    private Student head;
    private Scanner sc = new Scanner(System.in);

    // Add at beginning
    public void addBeginning() {
        System.out.print("Roll: "); int r=sc.nextInt(); sc.nextLine();
        System.out.print("Name: "); String n=sc.nextLine();
        System.out.print("Age: "); int a=sc.nextInt(); sc.nextLine();
        System.out.print("Grade: "); String g=sc.nextLine();
        Student node = new Student(r,n,a,g);
        node.next = head;
        head = node;
        System.out.println("Added at beginning.");
    }

    // Add at end
    public void addEnd() {
        System.out.print("Roll: "); int r=sc.nextInt(); sc.nextLine();
        System.out.print("Name: "); String n=sc.nextLine();
        System.out.print("Age: "); int a=sc.nextInt(); sc.nextLine();
        System.out.print("Grade: "); String g=sc.nextLine();
        Student node = new Student(r,n,a,g);
        if(head==null){ head=node; System.out.println("Added as first element."); return; }
        Student cur=head;
        while(cur.next!=null) cur=cur.next;
        cur.next=node;
        System.out.println("Added at end.");
    }

    // Add at position (1-based)
    public void addAtPosition() {
        System.out.print("Position (1-based): "); int pos=sc.nextInt(); sc.nextLine();
        if(pos<=0){ System.out.println("Invalid position."); return; }
        System.out.print("Roll: "); int r=sc.nextInt(); sc.nextLine();
        System.out.print("Name: "); String n=sc.nextLine();
        System.out.print("Age: "); int a=sc.nextInt(); sc.nextLine();
        System.out.print("Grade: "); String g=sc.nextLine();
        Student node = new Student(r,n,a,g);
        if(pos==1){ node.next=head; head=node; System.out.println("Inserted at position 1."); return; }
        Student cur=head; int i=1;
        while(cur!=null && i<pos-1){ cur=cur.next; i++; }
        if(cur==null){ System.out.println("Position out of range."); return; }
        node.next = cur.next;
        cur.next = node;
        System.out.println("Inserted at position "+pos);
    }

    // Delete by roll
    public void deleteByRoll() {
        System.out.print("Enter Roll to delete: "); int r=sc.nextInt(); sc.nextLine();
        if(head==null){ System.out.println("Empty list."); return; }
        if(head.roll==r){ head=head.next; System.out.println("Deleted head."); return; }
        Student cur=head;
        while(cur.next!=null && cur.next.roll!=r) cur=cur.next;
        if(cur.next==null){ System.out.println("Roll not found."); return; }
        cur.next = cur.next.next;
        System.out.println("Deleted roll "+r);
    }

    // Search by roll
    public Student searchByRoll(int r) {
        Student cur=head;
        while(cur!=null){
            if(cur.roll==r) return cur;
            cur=cur.next;
        }
        return null;
    }

    public void searchAndDisplay() {
        System.out.print("Enter Roll to search: "); int r=sc.nextInt(); sc.nextLine();
        Student s = searchByRoll(r);
        if(s==null) System.out.println("Not found.");
        else System.out.println("Found: Roll:"+s.roll+" Name:"+s.name+" Age:"+s.age+" Grade:"+s.grade);
    }

    // Update grade
    public void updateGrade() {
        System.out.print("Enter Roll to update grade: "); int r=sc.nextInt(); sc.nextLine();
        Student s = searchByRoll(r);
        if(s==null){ System.out.println("Not found."); return; }
        System.out.print("New Grade: "); String g=sc.nextLine();
        s.grade = g;
        System.out.println("Grade updated.");
    }

    // Display all
    public void displayAll() {
        if(head==null){ System.out.println("No records."); return; }
        Student cur=head;
        System.out.println("Student Records:");
        while(cur!=null){
            System.out.println("Roll:"+cur.roll+" Name:"+cur.name+" Age:"+cur.age+" Grade:"+cur.grade);
            cur=cur.next;
        }
    }

    // Menu
    public void menu() {
        while(true){
            System.out.println("\n--- Student Manager ---");
            System.out.println("1. Add at beginning\n2. Add at end\n3. Add at position\n4. Delete by Roll\n5. Search by Roll\n6. Update Grade\n7. Display all\n8. Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: addBeginning(); break;
                case 2: addEnd(); break;
                case 3: addAtPosition(); break;
                case 4: deleteByRoll(); break;
                case 5: searchAndDisplay(); break;
                case 6: updateGrade(); break;
                case 7: displayAll(); break;
                case 8: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){
        StudentManager sm = new StudentManager();
        sm.menu();
    }
}
