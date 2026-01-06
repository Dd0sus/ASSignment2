public class Manager extends Staff {

    private int teamSize;

    public Manager(int id, String name, double salary, int teamSize) {
        super(id, name, salary, "Manager");
        this.teamSize = teamSize;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize >= 0) {
            this.teamSize = teamSize;
        }
    }

    @Override
    public void work() {
        System.out.println("Manager is managing a team of " + teamSize + " employees.");
    }

    @Override
    public String toString() {
        return "Manager{id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", teamSize=" + teamSize +
                '}';
    }
}
