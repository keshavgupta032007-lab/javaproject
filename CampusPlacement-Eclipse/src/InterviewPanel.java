public class InterviewPanel {
    private int panelId;
    private int companyId;
    private String panelName;
    public InterviewPanel(int panelId, int companyId, String panelName) {
        this.panelId = panelId;
        this.companyId = companyId;
        this.panelName = panelName;
    }
    public int getPanelId() {
        return panelId;
    }
    public int getCompanyId() {
        return companyId;
    }
    public String getPanelName() {
        return panelName;
    }
    @Override
    public String toString() {
        return panelId + " | " + companyId + " | " + panelName;
    }
}
