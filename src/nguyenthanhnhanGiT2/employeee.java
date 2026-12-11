package nguyenthanhnhanGiT2;

public class employeee {
	
	    private int id;
	    private String name; // Sửa thành String (viết hoa)
	    protected double basesalary;

	    // Constructor rỗng (Đã sửa tên trùng với class và xóa dòng lỗi)
	    public employeee() {
	    }

	    // Constructor có tham số (Đã sửa String và basesalary)
	    public employeee(int id, String name, double basesalary) {
	        this.id = id;
	        this.name = name;
	        this.basesalary = basesalary;
	    }

	    protected void infor() {
	        System.out.println(this.id);
	        System.out.println(this.name);
	    }
	}
