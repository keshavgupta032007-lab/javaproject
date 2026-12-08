import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.stream.Collectors;
public class PlacementService {
    private final CompanyDAO companyDAO = new CompanyDAO();
    private final ApplicationDAO applicationDAO = new ApplicationDAO();
    public void addCompany(Company company) {
        companyDAO.addCompany(company);
    }
    public void addRole(JobRole role) {
        checkCgpa(role.getMinCgpa());
        checkCompany(role.getCompanyId());
        companyDAO.addRole(role);
    }
    public void addPanel(InterviewPanel panel) {
        checkCompany(panel.getCompanyId());
        companyDAO.addPanel(panel);
    }
    public void addStudent(Student student) {
        checkCgpa(student.getCgpa());
        applicationDAO.addStudent(student);
    }
    public void addApplication(PlacementApplication app) {
        if (applicationDAO.getStudent(app.getStudentId()) == null || companyDAO.getRole(app.getRoleId()) == null) {
            throw new IllegalArgumentException("Student or role not found");
        }
        applicationDAO.addApplication(app);
    }
    public void addSlot(InterviewSlot slot) {
        checkSlot(slot);
        companyDAO.addSlot(slot);
    }
    public void checkSlot(InterviewSlot slot) {
        if (!slot.getEndTime().isAfter(slot.getStartTime())) {
            throw new IllegalArgumentException("End time must be after start time");
        }
        if (!slot.getStartTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Slot must be in the future");
        }
        JobRole role = companyDAO.getRole(slot.getRoleId());
        InterviewPanel panel = companyDAO.getPanel(slot.getPanelId());
        if (role == null || panel == null) {
            throw new IllegalArgumentException("Role or panel not found");
        }
        if (role.getCompanyId() != panel.getCompanyId()) {
            throw new IllegalArgumentException("Panel and role must belong to the same company");
        }
    }
    private void checkCompany(int id) {
        if (getCompany(id) == null) {
            throw new IllegalArgumentException("Company not found");
        }
    }
    public Company getCompany(int id) {
        return companyDAO.getCompany(id);
    }
    public InterviewPanel getPanel(int id) {
        return companyDAO.getPanel(id);
    }
    private void checkCgpa(double cgpa) {
        if (!Double.isFinite(cgpa) || cgpa < 0 || cgpa > 10) {
            throw new IllegalArgumentException("CGPA must be between 0 and 10");
        }
    }
    public ArrayList<Company> getCompanies() {
        return companyDAO.getCompanies();
    }
    public ArrayList<JobRole> getRoles() {
        return companyDAO.getRoles();
    }
    public ArrayList<InterviewPanel> getPanels() {
        return companyDAO.getPanels();
    }
    public ArrayList<Student> getStudents() {
        return applicationDAO.getStudents();
    }
    public ArrayList<PlacementApplication> getApplications() {
        return applicationDAO.getApplications();
    }
    public ArrayList<InterviewSlot> getSlots() {
        ArrayList<InterviewSlot> slots = companyDAO.getSlots();
        slots.sort(Comparator.comparing(InterviewSlot::getStartTime));
        return slots;
    }
    public HashMap<Integer, Student> getStudentMap() {
        HashMap<Integer, Student> students = new HashMap<>();
        for (Student student : getStudents()) {
            students.put(student.getStudentId(), student);
        }
        return students;
    }
    public HashMap<Integer, JobRole> getRoleMap() {
        HashMap<Integer, JobRole> roles = new HashMap<>();
        for (JobRole role : getRoles()) {
            roles.put(role.getRoleId(), role);
        }
        return roles;
    }
    public HashMap<Integer, PlacementApplication> getApplicationMap() {
        HashMap<Integer, PlacementApplication> applications = new HashMap<>();
        for (PlacementApplication app : getApplications()) {
            applications.put(app.getApplicationId(), app);
        }
        return applications;
    }
    public HashMap<Integer, InterviewSlot> getSlotMap() {
        HashMap<Integer, InterviewSlot> slots = new HashMap<>();
        for (InterviewSlot slot : getSlots()) {
            slots.put(slot.getSlotId(), slot);
        }
        return slots;
    }
    public boolean isEligible(Student student, JobRole role) {
        return student != null && role != null && student.getCgpa() >= role.getMinCgpa();
    }
    public ArrayList<PlacementApplication> getEligibleApplications() {
        HashMap<Integer, Student> students = getStudentMap();
        HashMap<Integer, JobRole> roles = getRoleMap();
        return getApplications().stream()
                .filter(app -> isEligible(students.get(app.getStudentId()), roles.get(app.getRoleId())))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
