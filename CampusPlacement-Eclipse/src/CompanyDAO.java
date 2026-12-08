import java.util.ArrayList;
public class CompanyDAO {
    private final ArrayList<Company> companies = new ArrayList<>();
    private final ArrayList<JobRole> roles = new ArrayList<>();
    private final ArrayList<InterviewPanel> panels = new ArrayList<>();
    private final ArrayList<InterviewSlot> slots = new ArrayList<>();
    public void addCompany(Company company) {
        if (getCompany(company.getCompanyId()) != null) {
            throw new IllegalArgumentException("Company ID already exists");
        }
        companies.add(company);
    }
    public Company getCompany(int id) {
        for (Company company : companies) {
            if (company.getCompanyId() == id) return company;
        }
        return null;
    }
    public ArrayList<Company> getCompanies() {
        return new ArrayList<>(companies);
    }
    public void addRole(JobRole role) {
        if (getRole(role.getRoleId()) != null) {
            throw new IllegalArgumentException("Role ID already exists");
        }
        roles.add(role);
    }
    public JobRole getRole(int id) {
        for (JobRole role : roles) {
            if (role.getRoleId() == id) return role;
        }
        return null;
    }
    public ArrayList<JobRole> getRoles() {
        return new ArrayList<>(roles);
    }
    public void addPanel(InterviewPanel panel) {
        if (getPanel(panel.getPanelId()) != null) {
            throw new IllegalArgumentException("Panel ID already exists");
        }
        panels.add(panel);
    }
    public InterviewPanel getPanel(int id) {
        for (InterviewPanel panel : panels) {
            if (panel.getPanelId() == id) return panel;
        }
        return null;
    }
    public ArrayList<InterviewPanel> getPanels() {
        return new ArrayList<>(panels);
    }
    public void addSlot(InterviewSlot slot) {
        if (getSlot(slot.getSlotId()) != null) {
            throw new IllegalArgumentException("Slot ID already exists");
        }
        slots.add(slot);
    }
    public InterviewSlot getSlot(int id) {
        for (InterviewSlot slot : slots) {
            if (slot.getSlotId() == id) return slot;
        }
        return null;
    }
    public ArrayList<InterviewSlot> getSlots() {
        return new ArrayList<>(slots);
    }
}
