import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
public class ReportService {
    private final PlacementService placement;
    private final ScheduleService schedule;
    public ReportService(PlacementService placement, ScheduleService schedule) {
        this.placement = placement;
        this.schedule = schedule;
    }
    public void recruiterSchedule() {
        printSchedule(schedule.getInterviews());
    }
    public void pendingInterviews() {
        List<Interview> pending = schedule.getInterviews().stream()
                .filter(i -> "Scheduled".equals(i.getStatus()))
                .collect(Collectors.toList());
        printSchedule(pending);
    }
    private void printSchedule(List<Interview> interviews) {
        HashMap<Integer, Student> students = placement.getStudentMap();
        HashMap<Integer, JobRole> roles = placement.getRoleMap();
        HashMap<Integer, PlacementApplication> apps = placement.getApplicationMap();
        HashMap<Integer, InterviewSlot> slots = placement.getSlotMap();
        HashMap<Integer, Company> companies = new HashMap<>();
        HashMap<Integer, InterviewPanel> panels = new HashMap<>();
        for (Company c : placement.getCompanies()) companies.put(c.getCompanyId(), c);
        for (InterviewPanel p : placement.getPanels()) panels.put(p.getPanelId(), p);
        interviews.sort(Comparator.comparing((Interview i) -> {
            JobRole role = roles.get(apps.get(i.getApplicationId()).getRoleId());
            return companies.get(role.getCompanyId()).getCompanyName();
        }).thenComparing(i -> slots.get(i.getSlotId()).getStartTime()));
        if (interviews.isEmpty()) {
            System.out.println("No interviews found.");
            return;
        }
        System.out.println("ID | Student | Company | Role | Panel | Start | End | Status | Result");
        for (Interview i : interviews) {
            PlacementApplication app = apps.get(i.getApplicationId());
            Student student = students.get(app.getStudentId());
            JobRole role = roles.get(app.getRoleId());
            InterviewSlot slot = slots.get(i.getSlotId());
            Company company = companies.get(role.getCompanyId());
            InterviewPanel panel = panels.get(slot.getPanelId());
            System.out.println(i.getInterviewId() + " | " + student.getStudentName() + " | "
                    + company.getCompanyName() + " | " + role.getRoleName() + " | "
                    + panel.getPanelName() + " | " + slot.getStartTime() + " | " + slot.getEndTime()
                    + " | " + i.getStatus() + " | " + i.getSelectionResult());
        }
    }
    public void selectionSummary() {
        ArrayList<Interview> interviews = schedule.getInterviews();
        HashMap<Integer, PlacementApplication> apps = placement.getApplicationMap();
        HashMap<Integer, JobRole> roles = placement.getRoleMap();
        ArrayList<Company> companies = placement.getCompanies();
        companies.sort(Comparator.comparing(Company::getCompanyName));
        if (companies.isEmpty()) System.out.println("No companies found.");
        for (Company company : companies) {
            int selected = 0;
            int notSelected = 0;
            for (Interview interview : interviews) {
                if (!"Completed".equals(interview.getStatus())) continue;
                PlacementApplication app = apps.get(interview.getApplicationId());
                JobRole role = roles.get(app.getRoleId());
                if (role.getCompanyId() != company.getCompanyId()) continue;
                if ("Selected".equals(interview.getSelectionResult())) selected++;
                else if ("Not Selected".equals(interview.getSelectionResult())) notSelected++;
            }
            System.out.println(company.getCompanyName() + " | Selected: " + selected
                    + " | Not Selected: " + notSelected);
        }
    }
}
