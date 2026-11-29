import java.time.LocalDateTime;
public class InterviewSlot {
    private int slotId;
    private int roleId;
    private int panelId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    public InterviewSlot(int slotId, int roleId, int panelId, LocalDateTime startTime, LocalDateTime endTime) {
        this.slotId = slotId;
        this.roleId = roleId;
        this.panelId = panelId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    public int getSlotId() {
        return slotId;
    }
    public int getRoleId() {
        return roleId;
    }
    public int getPanelId() {
        return panelId;
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }
    public LocalDateTime getEndTime() {
        return endTime;
    }
    @Override
    public String toString() {
        return slotId + " | " + roleId + " | " + panelId + " | " + startTime + " | " + endTime;
    }
}
