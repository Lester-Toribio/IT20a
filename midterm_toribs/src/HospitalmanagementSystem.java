
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;


public class HospitalmanagementSystem {
    
    public static void main(String[] args) {

        Queue<String> arrival = new LinkedList<>();

        PriorityQueue<String> priority = new PriorityQueue<>();

        arrival.add("Anna (Severity: 3)");
        arrival.add("Bob (Severity: 1)");
        arrival.add("Carla (Severity: 2)");
        arrival.add("Dave (Severity: 1)");

        
        priority.add("1:Bob");
        priority.add("3:Anna");
        priority.add("2:Carla");
        priority.add("1:Dave");

        System.out.println("=== Arrival Order ===");
        System.out.println("Arrival Order: " + arrival);

        System.out.println("\n=== Treatment Order ===");

        while (!priority.isEmpty()) {
            String patient = priority.poll();
            String[] parts = patient.split(":");
            String severity = parts[0];
            String name = parts[1];
            System.out.println("Treating: " + name + " (Severity: " + severity + ")");
        }
    }
}



