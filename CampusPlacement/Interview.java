public class Interview {
    private int interviewId;
    private int applicationId;
    private int slotId;
    private String status;
    private String selectionResult;
    public Interview(int interviewId, int applicationId, int slotId, String status, String selectionResult) {
        this.interviewId = interviewId;
        this.applicationId = applicationId;
        this.slotId = slotId;
        this.status = status;
        this.selectionResult = selectionResult;
    }
    public int getInterviewId() {
        return interviewId;
    }
    public int getApplicationId() {
        return applicationId;
    }
    public int getSlotId() {
        return slotId;
    }
    public String getStatus() {
        return status;
    }
    public String getSelectionResult() {
        return selectionResult;
    }
    @Override
    public String toString() {
        return interviewId + " | " + applicationId + " | " + slotId + " | " + status + " | " + selectionResult;
    }
}
