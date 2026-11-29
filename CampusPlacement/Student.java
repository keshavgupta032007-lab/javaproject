public class Student {
    private int studentId;
    private String studentName;
    private double cgpa;
    public Student(int studentId, String studentName, double cgpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.cgpa = cgpa;
    }
    public int getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public double getCgpa() {
        return cgpa;
    }
    @Override
    public String toString() {
        return studentId + " | " + studentName + " | " + cgpa;
    }
}
