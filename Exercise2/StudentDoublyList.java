package Exercise2;
public class StudentDoublyList {
    private class Node {
        Student data; Node next, prev;
        Node(Student data) { this.data = data; this.next = null; this.prev = null; }
    }
    private Node head, tail;
    public void insertEnd(Student student) {
        if (student == null) throw new IllegalArgumentException("Student cannot be null.");
        Node node = new Node(student);
        if (head == null) head = tail = node;
        else { node.prev = tail; tail.next = node; tail = node; }
    }
    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.getStudentId() == studentId) return current.data;
            current = current.next;
        }
        return null;
    }
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student == null) return false;
        student.setGrade(newGrade);
        return true;
    }
    public boolean delete(int studentId) {
        Node current = head;
        while (current != null && current.data.getStudentId() != studentId) current = current.next;
        if (current == null) return false;
        if (current == head) head = current.next;
        else current.prev.next = current.next;
        if (current == tail) tail = current.prev;
        else current.next.prev = current.prev;
        if (head == null) tail = null;
        return true;
    }
    public void displayForward() {
        System.out.println("\nStudent Records (Forward):");
        if (head == null) { System.out.println("No student records."); return; }
        Node current = head;
        while (current != null) { System.out.println(current.data); current = current.next; }
    }
    public void displayBackward() {
        System.out.println("\nStudent Records (Backward):");
        if (tail == null) { System.out.println("No student records."); return; }
        Node current = tail;
        while (current != null) { System.out.println(current.data); current = current.prev; }
    }
    public StudentDoublyList copy() {
        StudentDoublyList result = new StudentDoublyList();
        Node current = head;
        while (current != null) { result.insertEnd(current.data); current = current.next; }
        return result;
    }
    public void selectionSort() {
        Node current = head;
        while (current != null) {
            Node minNode = current;
            Node nextNode = current.next;
            while (nextNode != null) {
                if (nextNode.data.getGrade() < minNode.data.getGrade()) minNode = nextNode;
                nextNode = nextNode.next;
            }
            Student temp = current.data; current.data = minNode.data; minNode.data = temp;
            current = current.next;
        }
    }
    public void insertionSort() {
        if (head == null) return;

        Node current = head.next;
        while (current != null) {
            Student key = current.data;
            Node position = current;

            // Shift larger grades one position to the right.
            while (position.prev != null
                    && position.prev.data.getGrade() > key.getGrade()) {
                position.data = position.prev.data;
                position = position.prev;
            }

            // Place the saved student reference in its sorted position.
            position.data = key;
            current = current.next;
        }
    }
}
