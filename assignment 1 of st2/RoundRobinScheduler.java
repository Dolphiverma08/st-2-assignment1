import java.util.Scanner;
import java.util.ArrayList;

class Process {
    int pid;
    int burst;
    int remaining;
    int priority;
    Process next;
    Process(int pid, int burst, int priority){ this.pid=pid; this.burst=burst; this.remaining=burst; this.priority=priority; next=null; }
}

public class RoundRobinScheduler {
    private Process tail; // circular queue
    private Scanner sc = new Scanner(System.in);

    public void addProcessEnd(){
        System.out.print("Process ID: "); int pid=sc.nextInt();
        System.out.print("Burst Time: "); int burst=sc.nextInt();
        System.out.print("Priority: "); int pr=sc.nextInt(); sc.nextLine();
        Process p = new Process(pid, burst, pr);
        if(tail==null){ tail=p; tail.next=tail; System.out.println("Added as only process."); return; }
        p.next = tail.next; tail.next = p; tail = p;
        System.out.println("Added process.");
    }

    public void removeByPidAfterExecution(int pid){
        if(tail==null) return;
        Process head = tail.next;
        if(head.pid==pid){
            if(head==tail){ tail=null; return; }
            tail.next = head.next;
            return;
        }
        Process cur = head;
        while(cur.next!=head && cur.next.pid!=pid) cur=cur.next;
        if(cur.next==head) return;
        if(cur.next==tail) tail = cur;
        cur.next = cur.next.next;
    }

    // Simulate RR with given time quantum
    public void simulateRR(){
        if(tail==null){ System.out.println("No processes."); return; }
        System.out.print("Time Quantum: "); int tq=sc.nextInt(); sc.nextLine();
        ArrayList<Integer> completionTimes = new ArrayList<>();
        ArrayList<Integer> pids = new ArrayList<>();
        ArrayList<Integer> turnAround = new ArrayList<>();
        ArrayList<Integer> waiting = new ArrayList<>();

        int time=0;
        // copy of processes: we'll operate on the circular list directly but remove processes when done
        Process cur = tail.next;
        while(tail!=null){
            // execute cur for tq or remaining
            int exec = Math.min(cur.remaining, tq);
            System.out.println("Time "+time+" -> executing PID "+cur.pid+" for "+exec+" units.");
            cur.remaining -= exec;
            time += exec;
            if(cur.remaining==0){
                System.out.println("Process "+cur.pid+" completed at time "+time);
                // compute turnaround = completion - arrival(assume arrival 0), waiting = turnaround - burst
                pids.add(cur.pid);
                turnAround.add(time);
                // find original burst by sum: we stored in object 'burst'
                waiting.add(time - cur.burst);
                int completedPid = cur.pid;
                // move pointer and remove current
                Process next = cur.next;
                removeByPidAfterExecution(completedPid);
                if(tail==null) break;
                cur = next;
            } else {
                cur = cur.next;
            }
            // Display current circular queue after each execution
            displayQueue();
        }

        // Calculate averages
        double avgWT=0, avgTAT=0;
        for(int i=0;i<pids.size();i++){ avgTAT += turnAround.get(i); avgWT += waiting.get(i); }
        if(pids.size()>0){ avgTAT/=pids.size(); avgWT/=pids.size(); }
        System.out.println("Average Waiting Time: "+avgWT);
        System.out.println("Average Turnaround Time: "+avgTAT);
    }

    public void displayQueue(){
        if(tail==null){ System.out.println("Queue empty."); return; }
        Process cur = tail.next;
        System.out.print("Queue: ");
        do {
            System.out.print("["+cur.pid+":rem="+cur.remaining+"] ");
            cur = cur.next;
        } while(cur!=tail.next);
        System.out.println();
    }

    public void menu(){
        while(true){
            System.out.println("\n--- Round Robin Scheduler (Circular) ---");
            System.out.println("1.Add Process 2.Display Queue 3.Simulate RR 4.Exit");
            System.out.print("Choice: "); int c=sc.nextInt(); sc.nextLine();
            switch(c){
                case 1: addProcessEnd(); break;
                case 2: displayQueue(); break;
                case 3: simulateRR(); break;
                case 4: System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    public static void main(String[] args){ new RoundRobinScheduler().menu(); }
}

