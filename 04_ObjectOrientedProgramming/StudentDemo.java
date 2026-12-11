// Demonstrate classes, constructors and encapsulation.
public class StudentDemo {
    static class Student {
        private final String name;
        private int marks;
        Student(String name, int marks) {
            this.name = name;
            setMarks(marks);
        }
        void setMarks(int marks) {
            if (marks < 0 || marks > 100) throw new IllegalArgumentException("Invalid marks");
            this.marks = marks;
        }
        int getMarks() { return marks; }
        String getName() { return name; }
    }
    public static void main(String[] args) {
        Student student = new Student("Aman", 82);
        student.setMarks(90);
        System.out.println(student.getName() + ": " + student.getMarks());
    }
}
