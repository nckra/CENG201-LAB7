package Exercise1;
public class Queue {
    private Node front, rear;
    public Queue() { front = null; rear = null; }
    public void enqueue(int value) {
        Node node = new Node(value);
        if (isEmpty()) { front = rear = node; }
        else { rear.next = node; rear = node; }
    }
    public int dequeue() {
        if (isEmpty()) throw new IllegalStateException("Queue is empty.");
        int value = front.data;
        front = front.next;
        if (front == null) rear = null;
        return value;
    }
    public boolean isEmpty() { return front == null; }
    public void display() {
        if (isEmpty()) { System.out.println("Empty"); return; }
        Node current = front;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }
}
