package nguyenthanhnhanGiT2;


public class gioithieubanthan{ // <--- THÊM DÒNG NÀY ĐỂ KHAI BÁO LỚP

    // Thuộc tính của sinh viên
    private String hoVaTen;
    private String lop;
    private String truong;

    // Hàm khởi tạo (Constructor)
    public gioithieubanthan(String hoVaTen, String lop, String truong) {
        this.hoVaTen = hoVaTen;
        this.lop = lop;
        this.truong = truong;
    }

    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("=== THÔNG TIN SINH VIÊN ===");
        System.out.println("Họ và tên : " + this.hoVaTen);
        System.out.println("Lớp       : " + this.lop);
        System.out.println("Trường    : " + this.truong);
    }

    // Hàm chính (main) để chạy chương trình
    public static void main(String[] args) {
        // Khởi tạo đối tượng với thông tin yêu cầu
        gioithieubanthan sinhVien = new gioithieubanthan(
            "Nguyễn Thanh Nhân",
            "26GIT2",
            "Trường Đại học Công nghệ Thông tin và Truyền thông Việt - Hàn (VKU)"
        );

        // Gọi phương thức in thông tin ra màn hình
        sinhVien.hienThiThongTin();
    }
} // <--- ĐÓNG NGOẶC CỦA LỚP Ở CUỐI CÙNG


	
		
		
