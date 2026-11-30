package Exercise2;
public class Student {
    int studentId;
    String name;
    int grade;
    public Student(int studentId, String name, int grade) {
        this.studentId = studentId; this.name = name; this.grade = grade;
    }
    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public int getGrade() { return grade; }
    public void setGrade(int grade) { this.grade = grade; }
    @Override public String toString() { return studentId + " - " + name + " - " + grade; }
}
