public class Staff {

    protected int id;
    protected String name;
    protected double salary;
    protected String role;

    public Staff(int id, String name, double salary, String role) {
        setId(id);
        setName(name);
        setSalary(salary);
        this.role = role;
    }

    public Staff() {
        this.id = 0;
        this.name = "unknown";
        this.salary = 0.0;
        this.role = "staff";
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getRole() {
        return role;
    }


    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }


    public void work() {
        System.out.println("Staff member is working.");
    }

    @Override
    public String toString() {
        return "Staff{id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", role='" + role + '\'' +
                '}';
    }
}
