
package NetworkingAssigment;

public class CircularArrayQueue {
    private Packet[] queue;
    private int front;
    private int size;
    private int capacity;

    // Constructor
    public CircularArrayQueue() {
        capacity = 4;
        queue = new Packet[capacity];
        front = 0;
        size = 0;
    }

    // Enqueue
    public void enqueue(Packet packet) {

        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + size) % capacity;

        queue[rear] = packet;
        size++;

        System.out.println(packet.getPacketID()
                + " added successfully.");
    }

    // Dequeue
    public Packet dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty. Not Found.");
            return null;
        }

        Packet removed = queue[front];

        queue[front] = null;

        front = (front + 1) % capacity;

        size--;

        if (size == 0) {
            front = 0;
        }

        System.out.println(removed.getPacketID()
                + " removed from queue.");

        return removed;
    }

    // Size
    public int size() {
        return size;
    }

    // IsEmpty
    public boolean isEmpty() {
        return size == 0;
    }

    // IsFull
    public boolean isFull() {
        return size == capacity;
    }

    // Display All
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("Waiting Packets:");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            System.out.println(queue[index]);
        }
    }

    // Expand Capacity
    public void expandCapacity() {

        Packet[] newQueue = new Packet[capacity * 2];

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            newQueue[i] = queue[index];
        }

        queue = newQueue;

        capacity = capacity * 2;

        front = 0;

        System.out.println("Capacity expanded to "
                + capacity);
    }

    // Get Capacity
    public int getCapacity() {
        return capacity;
    }

    // Get Front Index
    public int getFront() {
        return front;
    }

    // Get Rear Index
    public int getRear() {

        if (size == 0) {
            return -1;
        }

        return (front + size - 1) % capacity;
    }
}