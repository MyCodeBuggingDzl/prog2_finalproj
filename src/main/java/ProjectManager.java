public class ProjectManager extends Manager implements BonusEligible {
    private String projectName;

    public ProjectManager() { this("P000", "Unassigned Project Manager", "Unassigned", 0.0, 0.0, "Unassigned Project"); }

    public ProjectManager(String id, String name, String department,
                          double annualSalary, double bonusRate) {
        this(id, name, department, annualSalary, bonusRate, "General Project");
    }

    public ProjectManager(String id, String name, String department,
                          double annualSalary, double bonusRate, String projectName) {
        super(id, name, department, annualSalary, bonusRate);
        if (projectName == null || projectName.isBlank()) throw new IllegalArgumentException("Project name cannot be blank.");
        this.projectName = projectName.trim();
    }

    public ProjectManager(ProjectManager other) {
        this(requireOther(other).getEmployeeId(), other.getName(), other.getDepartment(),
                other.getBaseSalary(), other.getBonusRate(), other.projectName);
    }

    private static ProjectManager requireOther(ProjectManager other) {
        if (other == null) throw new IllegalArgumentException("Source project manager cannot be null.");
        return other;
    }

    public String getProjectName() { return projectName; }

    @Override
    public double calculateBonus() { return getBaseSalary() * getBonusRate(); }
    public void setProjectName(String projectName) {
        if (projectName == null || projectName.isBlank()) throw new IllegalArgumentException("Project name cannot be blank.");
        this.projectName = projectName.trim();
    }

    @Override
    public String toString() { return super.toString() + " | Project: " + projectName; }
}
