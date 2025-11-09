import java.util.*;

class User {
    int id;
    String name;
    int age;
    List<Integer> friends; // store friend IDs
    User next;
    User(int id, String name, int age){ this.id=id; this.name=name; this.age=age; friends=new ArrayList<>(); next=null; }
}

public class SocialNetwork {
    private User head;
    private Scanner sc = new Scanner(System.in);

    public void addUser(){
        System.out.print("User ID: "); int id=sc.nextInt(); sc.nextLine();
        System.out.print("Name: "); String n=sc.nextLine();
        System.out.print("Age: "); int a=sc.nextInt(); sc.nextLine();
        User u = new User(id,n,a);
        u.next = head; head = u;
        System.out.println("User added.");
    }

    public User findUserById(int id){
        User cur=head;
        while(cur!=null){ if(cur.id==id) return cur; cur=cur.next; }
        return null;
    }

    public void addFriendConnection(){
        System.out.print("User ID 1: "); int a=sc.nextInt();
        System.out.print("User ID 2: "); int b=sc.nextInt(); sc.nextLine();
        if(a==b){ System.out.println("Cannot friend self."); return; }
        User u1 = findUserById(a); User u2 = findUserById(b);
        if(u1==null || u2==null){ System.out.println("One or both users not found."); return; }
        if(!u1.friends.contains(b)) u1.friends.add(b);
        if(!u2.friends.contains(a)) u2.friends.add(a);
        System.out.println("Friend connection added between "+a+" and "+b);
    }

    public void removeFriendConnection(){
        System.out.print("User ID 1: "); int a=sc.nextInt();
        System.out.print("User ID 2: "); int b=sc.nextInt(); sc.nextLine();
        User u1 = findUserById(a); User u2 = findUserById(b);
        if(u1==null || u2==null){ System.out.println("One or both users not found."); return; }
        u1.friends.remove(Integer.valueOf(b));
        u2.friends.remove(Integer.valueOf(a));
        System.out.println("Friend connection removed if existed.");
    }

    public void mutualFriends(){
        System.out.print("User ID 1: "); int a=sc.nextInt();
        System.out.print("User ID 2: "); int b=sc.nextInt(); sc.nextLine();
        User u1 = findUserById(a); User u2 = findUserById(b);
        if(u1==null || u2==null){ System.out.println("One or both users not found."); return; }
        Set<Integer> s = new HashSet<>(u1.friends);
        s.retainAll(u2.friends);
        if(s.isEmpty()) System.out.println("No mutual friends.");
        else System.out.println("Mutual friend IDs: "+s);
    }

    public void displayFriendsOfUser(){
        System.out.print("User ID: "); int id=sc.nextInt(); sc.nextLine();
        User u = findUserById(id);
        if(u==null){ System.out.println("Not found."); return; }
        System.out.println("Friends of "+u.name+" ("+u.id+"): "+u.friends);
    }

    public void searchUser(){
        System.out.println("1.By ID 2.By Name");
        int ch=sc.nextInt(); sc.nextLine();
        if(ch==1){ System.out.print("ID: "); int id=sc.nextInt(); sc.nextLine(); User u=findUserById(id); if(u==null) System.out.println("Not found"); else System.out.println("Found: "+u.name+" Age:"+u.age+" Friends:"+u.friends.size()); }
        else { System.out.print("Name: "); String nm=sc.nextLine(); User cur=head; boolean found=false; while(cur!=null){ if(cur.name.equalsIgnoreCase(nm)){ System.out.println("ID:"+cur.id+" Age:"+cur.age+" Friends:"+cur.friends.size()); found=true; } cur=cur.next; } if(!found) System.out.println("Not found"); }
    }

    public void countFriendsForEach(){
        User cur=head;
        while(cur!=null){ System.out.println("User "+cur.id+" ("+cur.name+") has "+cur.friends.size()+" friends."); cur=cur.next; }
    }

    public void displayAllUsers(){
        User cur=head;
        System.out.println("Users:");
        while(cur!=null){ System.out.println("ID:"+cur.id+" Name:"+cur.name+" Age:"+cur.age+" Friends:"+cur.friends); cur=cur.next; }
    }

    public void menu(){
        while(true){
            System.out.println("\n--- Social Network ---");
            System.out.println("1.Add User 2.Add Friend 3.Remove Friend 4.Mutual Friends 5.Display Friends 6.Search User 7.Count Friends 8.Display Users 9.Exit");
            System.out.print("Choice: "); int ch=sc.nextInt(); sc.nextLine();
            switch(ch){
                case 1: addUser(); break;
                case 2: addFriendConnection(); break;
                case 3: removeFriendConnection(); break;
                case 4: mutualFriends(); break;
                case 5: displayFriendsOfUser(); break;
                case 6: searchUser(); break;
                case 7: countFriendsForEach(); break;
                case 8: displayAllUsers(); break;
                case 9: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new SocialNetwork().menu(); }
}

