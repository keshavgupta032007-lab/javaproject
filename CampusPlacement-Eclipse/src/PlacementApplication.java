import java.time.LocalDate;
public class PlacementApplication {
    private int applicationId;
    private int studentId;
    private int roleId;
    private LocalDate preferredDate;
    private String preferredTimeWindow;
    public PlacementApplication(int applicationId, int studentId, int roleId, LocalDate preferredDate, String preferredTimeWindow) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.roleId = roleId;
        this.preferredDate = preferredDate;
        this.preferredTimeWindow = preferredTimeWindow;
    }
    public int getApplicationId() {
        return applicationId;
    }
    public int getStudentId() {
        return studentId;
    }
    public int getRoleId() {
        return roleId;
    }
    public LocalDate getPreferredDate() {
        return preferredDate;
    }
    public String getPreferredTimeWindow() {
        return preferredTimeWindow;
    }
    @Override
    public String toString() {
        return applicationId + " | " + studentId + " | " + roleId + " | " + preferredDate + " | " + preferredTimeWindow;
    }
}
