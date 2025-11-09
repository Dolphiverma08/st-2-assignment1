import java.util.Scanner;

class Item {
    String name;
    int id;
    int qty;
    double price;
    Item next;
    Item(int id, String name, int qty, double price){ this.id=id; this.name=name; this.qty=qty; this.price=price; next=null; }
}

public class InventoryManager {
    private Item head;
    private Scanner sc = new Scanner(System.in);

    public void addBeginning(){ Item it = readItem(); it.next=head; head=it; System.out.println("Added at beginning."); }
    public void addEnd(){ Item it = readItem(); if(head==null){ head=it; System.out.println("Added as only item."); return; } Item cur=head; while(cur.next!=null) cur=cur.next; cur.next=it; System.out.println("Added at end."); }
    public void addAtPosition(){ System.out.print("Position: "); int p=sc.nextInt(); sc.nextLine(); if(p<=0) { System.out.println("Invalid"); return; } Item it = readItem(); if(p==1){ it.next=head; head=it; System.out.println("Inserted at 1"); return; } Item cur=head; int i=1; while(cur!=null && i<p-1){ cur=cur.next; i++; } if(cur==null){ System.out.println("Position out of range; adding at end."); addEndFromItem(it); } else { it.next=cur.next; cur.next=it; System.out.println("Inserted at "+p); } }
    private void addEndFromItem(Item it){ if(head==null){ head=it; System.out.println("Added as only item."); return;} Item cur=head; while(cur.next!=null) cur=cur.next; cur.next=it; System.out.println("Added at end."); }

    private Item readItem(){ System.out.print("Item ID: "); int id=sc.nextInt(); sc.nextLine(); System.out.print("Item Name: "); String n=sc.nextLine(); System.out.print("Quantity: "); int q=sc.nextInt(); System.out.print("Price: "); double p=sc.nextDouble(); sc.nextLine(); return new Item(id,n,q,p); }

    public void removeById(){ System.out.print("Item ID to remove: "); int id=sc.nextInt(); sc.nextLine(); if(head==null){ System.out.println("Empty"); return;} if(head.id==id){ head=head.next; System.out.println("Removed head"); return;} Item cur=head; while(cur.next!=null && cur.next.id!=id) cur=cur.next; if(cur.next==null) System.out.println("Not found"); else { cur.next=cur.next.next; System.out.println("Removed"); } }

    public void updateQuantity(){ System.out.print("Item ID: "); int id=sc.nextInt(); sc.nextLine(); Item s=findById(id); if(s==null){ System.out.println("Not found"); return; } System.out.print("New quantity: "); int q=sc.nextInt(); sc.nextLine(); s.qty=q; System.out.println("Updated"); }

    public Item findById(int id){ Item cur=head; while(cur!=null){ if(cur.id==id) return cur; cur=cur.next; } return null; }

    public void searchByIdOrName(){ System.out.println("1.By ID 2.By Name"); int c=sc.nextInt(); sc.nextLine(); if(c==1){ System.out.print("ID: "); int id=sc.nextInt(); sc.nextLine(); Item s=findById(id); if(s==null) System.out.println("Not found"); else displayItem(s); } else { System.out.print("Name: "); String name=sc.nextLine(); Item cur=head; boolean found=false; while(cur!=null){ if(cur.name.equalsIgnoreCase(name)){ displayItem(cur); found=true;} cur=cur.next; } if(!found) System.out.println("Not found"); } }

    public void displayItem(Item s){ System.out.println("ID:"+s.id+" Name:"+s.name+" Qty:"+s.qty+" Price:"+s.price); }

    public void totalValue(){ double sum=0; Item cur=head; while(cur!=null){ sum += cur.qty * cur.price; cur=cur.next; } System.out.println("Total inventory value: "+sum); }

    // Sort by name or price - using merge sort for linked list
    private Item mergeSort(Item headRef, int mode){ // mode 1=name, 2=price
        if(headRef==null || headRef.next==null) return headRef;
        Item mid = getMiddle(headRef);
        Item nextOfMid = mid.next;
        mid.next = null;
        Item left = mergeSort(headRef, mode);
        Item right = mergeSort(nextOfMid, mode);
        return sortedMerge(left, right, mode);
    }

    private Item sortedMerge(Item a, Item b, int mode){
        if(a==null) return b;
        if(b==null) return a;
        Item result;
        if(mode==1){
            // compare name
            if(a.name.compareToIgnoreCase(b.name) <= 0){ result=a; result.next = sortedMerge(a.next,b,mode); }
            else { result=b; result.next = sortedMerge(a,b.next,mode); }
        } else {
            if(a.price <= b.price){ result=a; result.next = sortedMerge(a.next,b,mode); }
            else { result=b; result.next = sortedMerge(a,b.next,mode); }
        }
        return result;
    }

    private Item getMiddle(Item h){
        if(h==null) return h;
        Item slow=h, fast=h.next;
        while(fast!=null){
            fast = fast.next;
            if(fast!=null){ slow=slow.next; fast=fast.next; }
        }
        return slow;
    }

    public void sortInventory(){
        System.out.println("Sort by: 1.Name 2.Price"); int mode=sc.nextInt(); sc.nextLine();
        System.out.println("Order: 1.Ascending 2.Descending"); int ord=sc.nextInt(); sc.nextLine();
        head = mergeSort(head, (mode==1?1:2));
        if(ord==2) head = reverseList(head);
        System.out.println("Sorted.");
    }

    private Item reverseList(Item h){
        Item prev=null, cur=h;
        while(cur!=null){ Item nxt=cur.next; cur.next=prev; prev=cur; cur=nxt; }
        return prev;
    }

    public void displayAll(){ if(head==null){ System.out.println("Empty"); return;} Item cur=head; System.out.println("Inventory:"); while(cur!=null){ displayItem(cur); cur=cur.next; } }

    public void menu(){
        while(true){
            System.out.println("\n--- Inventory Manager ---");
            System.out.println("1.Add Beg 2.Add End 3.Add Pos 4.Remove by ID 5.Update Qty 6.Search 7.Total Value 8.Sort 9.Display 10.Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: addBeginning(); break;
                case 2: addEnd(); break;
                case 3: addAtPosition(); break;
                case 4: removeById(); break;
                case 5: updateQuantity(); break;
                case 6: searchByIdOrName(); break;
                case 7: totalValue(); break;
                case 8: sortInventory(); break;
                case 9: displayAll(); break;
                case 10: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new InventoryManager().menu(); }
}

