import java.util.ArrayList;
public class ApplicationDAO {
    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<PlacementApplication> applications = new ArrayList<>();
    public void addStudent(Student student) {
        if (getStudent(student.getStudentId()) != null) {
            throw new IllegalArgumentException("Student ID already exists");
        }
        students.add(student);
    }
    public Student getStudent(int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) return student;
        }
        return null;
    }
    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }
    public void addApplication(PlacementApplication app) {
        if (getApplication(app.getApplicationId()) != null) {
            throw new IllegalArgumentException("Application ID already exists");
        }
        applications.add(app);
    }
    public PlacementApplication getApplication(int id) {
        for (PlacementApplication app : applications) {
            if (app.getApplicationId() == id) return app;
        }
        return null;
    }
    public ArrayList<PlacementApplication> getApplications() {
        return new ArrayList<>(applications);
    }
}
