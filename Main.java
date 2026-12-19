package NetworkingAssigment;

public class Main {

    public static void main(String[] args) {

        CircularArrayQueue q = new CircularArrayQueue();

        // Create 7 Packets
        Packet p101 = new Packet("192.168.1.10",
                "192.168.1.20", "TCP");

        Packet p102 = new Packet("192.168.1.11",
                "192.168.1.21", "UDP");

        Packet p103 = new Packet("192.168.1.12",
                "192.168.1.22", "ICMP");

        Packet p104 = new Packet("192.168.1.13",
                "192.168.1.23", "TCP");

        Packet p105 = new Packet("192.168.1.14",
                "192.168.1.24", "UDP");

        Packet p106 = new Packet("192.168.1.15",
                "192.168.1.25", "TCP");

        Packet p107 = new Packet("192.168.1.16",
                "192.168.1.26", "ICMP");


        // STEP 1: Empty Queue Test
        System.out.println("\n--- STEP 1 ---");

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        q.dequeue();


        // STEP 2: Enqueue P101 to P104
        System.out.println("\n--- STEP 2 ---");

        q.enqueue(p101);
        q.enqueue(p102);
        q.enqueue(p103);
        q.enqueue(p104);

        System.out.println("Size: " + q.size());
        System.out.println("Full: " + q.isFull());
        System.out.println("Capacity: " + q.getCapacity());


        // STEP 3: Dequeue Twice
        System.out.println("\n--- STEP 3 ---");

        q.dequeue();
        q.dequeue();

        System.out.println("Size: " + q.size());


        // STEP 4: Enqueue P105 and P106
        System.out.println("\n--- STEP 4 ---");

        q.enqueue(p105);
        q.enqueue(p106);

        System.out.println("Size: " + q.size());
        System.out.println("Front: " + q.getFront());
        System.out.println("Rear: " + q.getRear());

        q.displayAll();


        // STEP 5: Enqueue P107
        System.out.println("\n--- STEP 5 ---");

        q.enqueue(p107);

        System.out.println("Capacity: " + q.getCapacity());
        System.out.println("Size: " + q.size());

        q.displayAll();


        // STEP 6: Display and Dequeue All
        System.out.println("\n--- STEP 6 ---");

        q.displayAll();

        while (!q.isEmpty()) {
            q.dequeue();
        }

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());


        // STEP 7: Expand Capacity Separately
        System.out.println("\n--- STEP 7 ---");

        q.enqueue(p101);
        q.enqueue(p102);
        q.enqueue(p103);

        int oldSize = q.size();

        q.expandCapacity();

        System.out.println("Capacity: " + q.getCapacity());
        System.out.println("Size: " + q.size());

        q.displayAll();

        System.out.println("Size unchanged: "
                + (oldSize == q.size()));

    }
}