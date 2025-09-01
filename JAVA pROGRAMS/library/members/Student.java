package library.members;

// Student class
public class Student {
    private String name;
    private String studentId;

    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
    }

    public void displayMemberInfo() {
        System.out.println("Student Name: " + name + ", ID: " + studentId);
    }

    public String getName() {
        return name;
    }
}
