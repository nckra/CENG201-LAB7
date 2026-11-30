package Exercise2;
public class Main {
    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();
        Student[] students = {
            new Student(24444001, "Ali", 0), new Student(24444002, "Ayse", 0),
            new Student(24444003, "Mehmet", 0), new Student(24444004, "Zeynep", 0),
            new Student(24444005, "Can", 0)
        };
        for (Student student : students) {
            studentList.insertEnd(student);
            waitingQueue.enqueue(student);
        }
        waitingQueue.display();
        System.out.println("\n--- Grading Assignments ---");
        gradeNextStudent(waitingQueue, studentList, 80);
        gradeNextStudent(waitingQueue, studentList, 95);
        gradeNextStudent(waitingQueue, studentList, 65);
        waitingQueue.display();

        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) System.out.println("Student found: " + found);
        else System.out.println("Student not found.");

        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) System.out.println("Student 24444005 deleted successfully.");
        else System.out.println("Student 24444005 was not found.");

        studentList.displayForward();
        StudentDoublyList selectionList = studentList.copy();
        StudentDoublyList insertionList = studentList.copy();

        System.out.println("\n--- Selection Sort Result ---");
        selectionList.selectionSort();
        selectionList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        insertionList.insertionSort();
        insertionList.displayForward();
    }
    private static void gradeNextStudent(StudentQueue queue, StudentDoublyList list, int grade) {
        Student student = queue.dequeue();
        if (student == null) { System.out.println("No student is waiting to be graded."); return; }
        list.updateGrade(student.getStudentId(), grade);
        System.out.println(student.getName() + " graded: " + grade);
    }
}
