package nguyenthanhnhanGiT2;

	

	import java.util.ArrayList;
	import java.util.List;

	public class EnterpriseManager {
	    private List<Employee> employeeList = new ArrayList<>();

	    public void addEmployee(Employee emp) {
	        employeeList.add(emp);
	        System.out.println("Thêm thành công: " + emp.getName());
	    }

	    public void showAllEmployees() {
	        if (employeeList.isEmpty()) {
	            System.out.println("Danh sách nhân viên trống.");
	            return;
	        }
	        System.out.println("\n--- DANH SÁCH NHÂN VIÊN ---");
	        for (Employee emp : employeeList) {
	            System.out.println(emp);
	        }
	    }

	    public Employee findEmployeeById(String id) {
	        for (Employee emp : employeeList) {
	            if (emp.getId().equalsIgnoreCase(id)) return emp;
	        }
	        return null;
	    }

	    public boolean deleteEmployee(String id) {
	        Employee emp = findEmployeeById(id);
	        if (emp != null) {
	            employeeList.remove(emp);
	            return true;
	        }
	        return false;
	    }
	}


