import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
public class ScheduleService {
    private final PlacementService placement;
    private final InterviewDAO interviewDAO = new InterviewDAO();
    public ScheduleService(PlacementService placement) {
        this.placement = placement;
    }
    public void allocateInterview(int appId, int slotId) {
        checkAllocation(appId, slotId, 0);
        interviewDAO.saveScheduledInterview(appId, slotId);
    }
    private void checkAllocation(int appId, int slotId, int oldId) {
        HashMap<Integer, PlacementApplication> apps = placement.getApplicationMap();
        HashMap<Integer, InterviewSlot> slots = placement.getSlotMap();
        PlacementApplication app = apps.get(appId);
        InterviewSlot slot = slots.get(slotId);
        if (app == null || slot == null) {
            throw new IllegalArgumentException("Application or slot not found");
        }
        Student student = placement.getStudentMap().get(app.getStudentId());
        JobRole role = placement.getRoleMap().get(app.getRoleId());
        if (!placement.isEligible(student, role)) {
            throw new IllegalArgumentException("Student is not eligible");
        }
        if (slot.getRoleId() != role.getRoleId()) {
            throw new IllegalArgumentException("Slot does not match the role");
        }
        placement.checkSlot(slot);
        for (Interview interview : getInterviews()) {
            if (!"Scheduled".equals(interview.getStatus()) || interview.getInterviewId() == oldId) continue;
            InterviewSlot booked = slots.get(interview.getSlotId());
            PlacementApplication bookedApp = apps.get(interview.getApplicationId());
            if (overlaps(booked, slot) && (bookedApp.getStudentId() == student.getStudentId()
                    || booked.getPanelId() == slot.getPanelId() || booked.getSlotId() == slotId)) {
                throw new IllegalStateException("Interview time conflict");
            }
        }
    }
    public void rescheduleInterview(int interviewId, int newSlotId) {
        Interview old = interviewDAO.getInterview(interviewId);
        if (old == null || !"Scheduled".equals(old.getStatus())) {
            throw new IllegalArgumentException("Scheduled interview not found");
        }
        if (old.getSlotId() == newSlotId) throw new IllegalArgumentException("Choose a different slot");
        checkAllocation(old.getApplicationId(), newSlotId, interviewId);
        interviewDAO.updateStatus(interviewId, "Rescheduled", "Pending");
        interviewDAO.saveScheduledInterview(old.getApplicationId(), newSlotId);
    }
    public void cancelInterview(int id) {
        interviewDAO.updateStatus(id, "Cancelled", "Pending");
    }
    public void completeInterview(int id, String result) {
        if (!"Selected".equals(result) && !"Not Selected".equals(result)) {
            throw new IllegalArgumentException("Invalid selection result");
        }
        interviewDAO.updateStatus(id, "Completed", result);
    }
    public ArrayList<Interview> getInterviews() {
        return interviewDAO.getInterviews();
    }
    private boolean overlaps(InterviewSlot first, InterviewSlot second) {
        // Back-to-back interviews are allowed.
        return first.getStartTime().isBefore(second.getEndTime())
                && first.getEndTime().isAfter(second.getStartTime());
    }
    public ArrayList<InterviewSlot> getAvailableSlots() {
        ArrayList<InterviewSlot> available = new ArrayList<>();
        ArrayList<Interview> interviews = getInterviews();
        HashMap<Integer, InterviewSlot> slotMap = placement.getSlotMap();
        for (InterviewSlot slot : placement.getSlots()) {
            if (!slot.getStartTime().isAfter(LocalDateTime.now())) continue;
            boolean busy = false;
            for (Interview interview : interviews) {
                if (!"Scheduled".equals(interview.getStatus())) continue;
                InterviewSlot booked = slotMap.get(interview.getSlotId());
                if (booked.getSlotId() == slot.getSlotId()
                        || (booked.getPanelId() == slot.getPanelId() && overlaps(booked, slot))) {
                    busy = true;
                    break;
                }
            }
            if (!busy) available.add(slot);
        }
        return available;
    }
}
