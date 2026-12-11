package nguyenthanhnhanGiT2;

public class employee {
    private String id;
    private String name;
    private String role;
    private double salary;

    public employee(String id, String name, String role, double salary) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("Mã: %s | Tên: %s | Chức vụ: %s | Lương: %,.0f VNĐ", id, name, role, salary);
    }
}
