import java.util.Scanner;

class State {
    String content;
    State prev, next;
    State(String content){ this.content=content; prev=next=null; }
}

public class TextEditorUndoRedo {
    private State head; // oldest
    private State tail; // newest
    private State current; // current state pointer
    private int limit = 10; // history limit
    private Scanner sc = new Scanner(System.in);

    public TextEditorUndoRedo(){
        State initial = new State("");
        head = tail = current = initial;
    }

    public void typeText(){
        System.out.print("Enter text to append: ");
        String t = sc.nextLine();
        String newContent = current.content + t;
        addState(newContent);
        System.out.println("Text appended. Current content:\n" + current.content);
    }

    private void addState(String content){
        // if current is not the tail, drop forward history
        if(current!=tail){
            current.next = null;
            tail = current;
        }
        State node = new State(content);
        tail.next = node;
        node.prev = tail;
        tail = node;
        current = node;
        // enforce limit
        int count = 0;
        State tmp = tail;
        while(tmp!=null){ count++; tmp=tmp.prev; }
        while(count>limit){
            // remove head
            head = head.next;
            head.prev = null;
            count--;
        }
    }

    public void undo(){
        if(current.prev==null){ System.out.println("No more undo."); return;}
        current = current.prev;
        System.out.println("Undone. Current content:\n"+current.content);
    }

    public void redo(){
        if(current.next==null){ System.out.println("No more redo."); return;}
        current = current.next;
        System.out.println("Redone. Current content:\n"+current.content);
    }

    public void displayCurrent(){
        System.out.println("Current content:\n" + current.content);
    }

    public void setLimit(){
        System.out.print("New history limit: "); int l=sc.nextInt(); sc.nextLine();
        if(l<=0){ System.out.println("Invalid"); return; }
        limit = l;
        // trim if necessary
        int count=0; State tmp=tail; while(tmp!=null){ count++; tmp=tmp.prev; }
        while(count>limit){
            head = head.next; if(head!=null) head.prev=null;
            count--;
        }
        System.out.println("Limit set.");
    }

    public void menu(){
        while(true){
            System.out.println("\n--- Text Editor Undo/Redo ---");
            System.out.println("1.Type Text 2.Undo 3.Redo 4.Display Current 5.Set Limit 6.Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: typeText(); break;
                case 2: undo(); break;
                case 3: redo(); break;
                case 4: displayCurrent(); break;
                case 5: setLimit(); break;
                case 6: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new TextEditorUndoRedo().menu(); }
}
