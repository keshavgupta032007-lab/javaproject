import java.util.ArrayList;
public class InterviewDAO {
    private final ArrayList<Interview> interviews = new ArrayList<>();
    private int nextId = 1;
    public void saveScheduledInterview(int appId, int slotId) {
        interviews.add(new Interview(nextId++, appId, slotId, "Scheduled", "Pending"));
    }
    public Interview getInterview(int id) {
        for (Interview interview : interviews) {
            if (interview.getInterviewId() == id) return interview;
        }
        return null;
    }
    public void updateStatus(int id, String status, String result) {
        for (int i = 0; i < interviews.size(); i++) {
            Interview old = interviews.get(i);
            if (old.getInterviewId() == id && "Scheduled".equals(old.getStatus())) {
                interviews.set(i, new Interview(id, old.getApplicationId(), old.getSlotId(), status, result));
                return;
            }
        }
        throw new IllegalArgumentException("Scheduled interview not found");
    }
    public ArrayList<Interview> getInterviews() {
        return new ArrayList<>(interviews);
    }
}
