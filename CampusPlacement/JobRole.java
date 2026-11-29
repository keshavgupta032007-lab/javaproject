public class JobRole {
    private int roleId;
    private int companyId;
    private String roleName;
    private double minCgpa;
    public JobRole(int roleId, int companyId, String roleName, double minCgpa) {
        this.roleId = roleId;
        this.companyId = companyId;
        this.roleName = roleName;
        this.minCgpa = minCgpa;
    }
    public int getRoleId() {
        return roleId;
    }
    public int getCompanyId() {
        return companyId;
    }
    public String getRoleName() {
        return roleName;
    }
    public double getMinCgpa() {
        return minCgpa;
    }
    @Override
    public String toString() {
        return roleId + " | " + companyId + " | " + roleName + " | " + minCgpa;
    }
}
