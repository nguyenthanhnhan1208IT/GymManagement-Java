package nguyenthanhnhanGiT2;


import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class WebQuanLySinhVien {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/quanlysinhvien?useUnicode=true&characterEncoding=UTF-8";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "Nhan211280@px123";

    private static final String LT = String.valueOf((char) 60);
    private static final String GT = String.valueOf((char) 62);

    private static String el(String tag, String attrs, String content) {
        String a = (attrs == null || attrs.isEmpty()) ? "" : " " + attrs;
        return LT + tag + a + GT + content + LT + "/" + tag + GT;
    }

    private static String emptyEl(String tag, String attrs) {
        String a = (attrs == null || attrs.isEmpty()) ? "" : " " + attrs;
        return LT + tag + a + GT;
    }

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        int port = server.getAddress().getPort();

        server.createContext("/", exchange -> {
            try {
                if ("GET".equals(exchange.getRequestMethod())) {
                    Map<String, String> q = parseQuery(exchange.getRequestURI().getRawQuery());
                    guiPhanHoiHTML(exchange, renderTrangSinhVien(q.get("q"), q.get("lop"), q.get("edit")));
                } else {
                    guiPhanHoiHTML(exchange, "OK");
                }
            } catch (Throwable e) {
                e.printStackTrace();
                guiPhanHoiHTML(exchange, el("h3", "style='color:red'", "Loi he thong: " + e.getMessage()));
            }
        });

        server.createContext("/lop", exchange -> {
            try {
                if ("GET".equals(exchange.getRequestMethod())) {
                    guiPhanHoiHTML(exchange, renderTrangLop());
                } else {
                    guiPhanHoiHTML(exchange, "OK");
                }
            } catch (Throwable e) {
                e.printStackTrace();
                guiPhanHoiHTML(exchange, el("h3", "style='color:red'", "Loi he thong: " + e.getMessage()));
            }
        });

        server.createContext("/luu-sv", exchange -> {
            try {
                if ("POST".equals(exchange.getRequestMethod())) {
                    String formData = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                    Map<String, String> p = parseForm(formData);
                    if ("update".equals(p.get("action"))) {
                        capNhatSinhVien(p.get("masv"), p.get("ho"), p.get("ten"), p.get("congty"), p.get("malop"));
                    } else {
                        themSinhVien(p.get("masv"), p.get("ho"), p.get("ten"), p.get("congty"), p.get("malop"));
                    }
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
            chuyenHuong(exchange, "/");
        });

        server.createContext("/xoa-sv", exchange -> {
            try {
                Map<String, String> q = parseQuery(exchange.getRequestURI().getRawQuery());
                if (q.containsKey("masv")) xoaSinhVien(q.get("masv"));
            } catch (Throwable e) {
                e.printStackTrace();
            }
            chuyenHuong(exchange, "/");
        });

        server.createContext("/them-lop", exchange -> {
            try {
                if ("POST".equals(exchange.getRequestMethod())) {
                    String formData = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                    Map<String, String> p = parseForm(formData);
                    themLop(p.get("malop"), p.get("tenlop"), p.get("khoa"));
                }
            } catch (Throwable e) {
                e.printStackTrace();
            }
            chuyenHuong(exchange, "/lop");
        });

        server.createContext("/xoa-lop", exchange -> {
            try {
                Map<String, String> q = parseQuery(exchange.getRequestURI().getRawQuery());
                if (q.containsKey("malop")) xoaLop(q.get("malop"));
            } catch (Throwable e) {
                e.printStackTrace();
            }
            chuyenHuong(exchange, "/lop");
        });

        server.setExecutor(null);
        server.start();
        System.out.println("============================================================");
        System.out.println("CONG THONG TIN DAO TAO DA KHOI DONG THANH CONG!");
        System.out.println("Hay bam vao link nay: http://localhost:" + port);
        System.out.println("============================================================");
    }

    private static String getHeader(String activeTab) {
        String css = "* { box-sizing: border-box; font-family: Arial, Helvetica, sans-serif; }" +
                     "body { margin: 0; background: #f0f2f5; color: #333; }" +
                     ".navbar { background: linear-gradient(135deg, #003366 0%, #00509e 100%); color: white; padding: 15px 40px; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 8px rgba(0,0,0,0.15); }" +
                     ".brand { display: flex; align-items: center; gap: 12px; }" +
                     ".brand-icon { font-size: 18px; font-weight: bold; background: white; color: #003366; width: 48px; height: 48px; border-radius: 50%; display: flex; align-items: center; justify-content: center; }" +
                     ".brand-text h1 { margin: 0; font-size: 20px; }" +
                     ".brand-text p { margin: 2px 0 0; font-size: 12px; opacity: 0.85; }" +
                     ".nav-links a { color: white; text-decoration: none; padding: 10px 18px; border-radius: 6px; margin-left: 10px; font-weight: 500; }" +
                     ".nav-links a:hover, .nav-links a.active { background: rgba(255,255,255,0.25); font-weight: bold; }" +
                     ".container { max-width: 1150px; margin: 25px auto; padding: 0 20px; }" +
                     ".stats-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; margin-bottom: 25px; }" +
                     ".stat-card { background: white; padding: 20px; border-radius: 10px; box-shadow: 0 2px 6px rgba(0,0,0,0.06); border-left: 5px solid #00509e; }" +
                     ".stat-card.green { border-left-color: #28a745; }" +
                     ".stat-card.orange { border-left-color: #fd7e14; }" +
                     ".stat-card h3 { margin: 0; font-size: 13px; color: #666; text-transform: uppercase; }" +
                     ".stat-card .num { font-size: 28px; font-weight: bold; color: #003366; margin-top: 8px; }" +
                     ".card { background: white; padding: 25px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.06); margin-bottom: 25px; }" +
                     ".card-title { margin-top: 0; color: #003366; border-bottom: 2px solid #f0f2f5; padding-bottom: 12px; font-size: 18px; }" +
                     ".form-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(160px, 1fr)); gap: 12px; align-items: end; }" +
                     ".form-group label { display: block; font-size: 12px; font-weight: 600; margin-bottom: 5px; color: #555; }" +
                     "input, select { width: 100%; padding: 9px 12px; border: 1px solid #ced4da; border-radius: 6px; font-size: 14px; }" +
                     "input[readonly] { background: #e9ecef; cursor: not-allowed; }" +
                     ".btn { padding: 9px 16px; border: none; border-radius: 6px; cursor: pointer; font-weight: 600; font-size: 14px; text-decoration: none; display: inline-block; text-align: center; }" +
                     ".btn-primary { background: #00509e; color: white; }" +
                     ".btn-success { background: #28a745; color: white; }" +
                     ".btn-warning { background: #ffc107; color: #212529; padding: 5px 10px; font-size: 12px; }" +
                     ".btn-danger { background: #dc3545; color: white; padding: 5px 10px; font-size: 12px; }" +
                     ".btn-secondary { background: #6c757d; color: white; }" +
                     ".filter-bar { display: flex; gap: 10px; margin-bottom: 15px; flex-wrap: wrap; }" +
                     "table { width: 100%; border-collapse: collapse; }" +
                     "th { background: #f8f9fa; color: #003366; font-weight: 600; padding: 12px; text-align: left; border-bottom: 2px solid #dee2e6; }" +
                     "td { padding: 12px; border-bottom: 1px solid #eee; font-size: 14px; }" +
                     "tr:hover { background: #f8fbff; }" +
                     ".badge { padding: 4px 10px; border-radius: 20px; font-size: 12px; font-weight: 600; background: #e3f2fd; color: #0d47a1; }" +
                     ".badge-warn { background: #fff3cd; color: #856404; }" +
                     ".footer { text-align: center; padding: 20px; color: #777; font-size: 13px; }";

        String head = el("head", "",
                emptyEl("meta", "charset='UTF-8'") +
                el("title", "", "Cổng Thông Tin Đào Tạo - Quản Lý Sinh Viên") +
                el("style", "", css));

        String brand = el("div", "class='brand'",
                el("div", "class='brand-icon'", "EDU") +
                el("div", "class='brand-text'",
                        el("h1", "", "ĐẠI HỌC CÔNG NGHỆ & THÔNG TIN DSB") +
                        el("p", "", "Hệ thống Quản lý Hồ sơ Sinh viên & Lớp học")));

        String nav = el("div", "class='nav-links'",
        		el("a", "href='/' class='" + ("sv".equals(activeTab) ? "active" : "") + "'", "Danh sách Sinh viên") +
        		el("a", "href='/lop' class='" + ("lop".equals(activeTab) ? "active" : "") + "'", "Quản lý Lớp học"));
        		return emptyEl("!DOCTYPE html", "") + LT + "html lang='vi'" + GT + head + LT + "body" + GT +
        		el("div", "class='navbar'", brand + nav) +
        		LT + "div class='container'" + GT;
        		}
        		private static String getFooter() {
        		return LT + "/div" + GT +
        		el("div", "class='footer'", "2026 Phòng Đào Tạo - Hệ thống Quản lý Sinh viên (Java & MySQL)") +
        		LT + "/body" + GT + LT + "/html" + GT;
        		}
        		private static String renderTrangSinhVien(String keyword, String filterLop, String editMaSV) {
        		StringBuilder sb = new StringBuilder(getHeader("sv"));
        		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
        		int tongSV = 0, tongLop = 0, daCoCty = 0;
        		ResultSet rs1 = conn.createStatement().executeQuery("SELECT COUNT(1) FROM SinhVien");
        		if (rs1.next()) tongSV = rs1.getInt(1);
        		ResultSet rs2 = conn.createStatement().executeQuery("SELECT COUNT(1) FROM Lop");
        		if (rs2.next()) tongLop = rs2.getInt(1);
        		ResultSet rs3 = conn.createStatement().executeQuery("SELECT COUNT(1) FROM SinhVien WHERE CongTy IS NOT NULL AND TRIM(CongTy) <> ''");
        		if (rs3.next()) daCoCty = rs3.getInt(1);
        		String stats = el("div", "class='stat-card'", el("h3", "", "Tổng số Sinh viên") + el("div", "class='num'", String.valueOf(tongSV))) +
        		el("div", "class='stat-card green'", el("h3", "", "Tổng số Lớp học") + el("div", "class='num'", String.valueOf(tongLop))) +
        		el("div", "class='stat-card orange'", el("h3", "", "Đã có Công ty thực tập") + el("div", "class='num'", String.valueOf(daCoCty)));
        		sb.append(el("div", "class='stats-grid'", stats));
        		String eMa = "", eHo = "", eTen = "", eCty = "", eLop = "";
        		boolean isEdit = false;
        		if (editMaSV != null && !editMaSV.isEmpty()) {
        		PreparedStatement psEdit = conn.prepareStatement("SELECT * FROM SinhVien WHERE MaSV = ?");
        		psEdit.setString(1, editMaSV);
        		ResultSet rsEdit = psEdit.executeQuery();
        		if (rsEdit.next()) {
        		isEdit = true;
        		eMa = rsEdit.getString("MaSV");
        		eHo = rsEdit.getString("Ho");
        		eTen = rsEdit.getString("Ten");
        		eCty = rsEdit.getString("CongTy") != null ? rsEdit.getString("CongTy") : "";
        		eLop = rsEdit.getString("MaLop") != null ? rsEdit.getString("MaLop") : "";
        		}
        		}
        		StringBuilder lopOptions = new StringBuilder(el("option", "value=''", "-- Chưa xếp lớp --"));
        		ResultSet rsLop = conn.createStatement().executeQuery("SELECT MaLop, TenLop FROM Lop");
        		while (rsLop.next()) {
        		String ml = rsLop.getString("MaLop");
        		String sel = ml.equals(eLop) ? "selected" : "";
        		lopOptions.append(el("option", "value='" + ml + "' " + sel, rsLop.getString("TenLop")));
        		}
        		String formFields =
        		emptyEl("input", "type='hidden' name='action' value='" + (isEdit ? "update" : "insert") + "'") +
        		el("div", "class='form-group'", el("label", "", "Mã Sinh Viên *") + emptyEl("input", "type='text' name='masv' value='" + eMa + "' placeholder='VD: SV008' " + (isEdit ? "readonly" : "required"))) +
        		el("div", "class='form-group'", el("label", "", "Họ và Tên đệm *") + emptyEl("input", "type='text' name='ho' value='" + eHo + "' placeholder='VD: Nguyễn Văn' required")) +
        		el("div", "class='form-group'", el("label", "", "Tên *") + emptyEl("input", "type='text' name='ten' value='" + eTen + "' placeholder='VD: Nam' required")) +
        		el("div", "class='form-group'", el("label", "", "Lớp hành chính") + el("select", "name='malop'", lopOptions.toString())) +
        		el("div", "class='form-group'", el("label", "", "Đơn vị thực tập / Công ty") + emptyEl("input", "type='text' name='congty' value='" + eCty + "' placeholder='VD: FPT Software'")) +
        		el("div", "class='form-group'", el("button", "type='submit' class='btn " + (isEdit ? "btn-primary" : "btn-success") + "' style='width:100%'", isEdit ? "Lưu thay đổi" : "+ Thêm hồ sơ")) +
        		(isEdit ? el("div", "class='form-group'", el("a", "href='/' class='btn btn-secondary' style='width:100%'", "Hủy")) : "");
        		sb.append(el("div", "class='card'",
        		el("h2", "class='card-title'", isEdit ? "Cập nhật thông tin Sinh viên: " + eMa : "+ Tiếp nhận Sinh viên mới") +
        		el("form", "method='POST' action='/luu-sv' class='form-grid'", formFields)));
        		StringBuilder filterLopOpts = new StringBuilder(el("option", "value=''", "-- Tất cả các lớp --"));
        		ResultSet rsLopF = conn.createStatement().executeQuery("SELECT MaLop, TenLop FROM Lop");
        		while (rsLopF.next()) {
        		String ml = rsLopF.getString("MaLop");
        		String sel = ml.equals(filterLop) ? "selected" : "";
        		filterLopOpts.append(el("option", "value='" + ml + "' " + sel, rsLopF.getString("TenLop")));
        		}
        		String filterForm = el("form", "method='GET' action='/' class='filter-bar'",
        		emptyEl("input", "type='text' name='q' value='" + (keyword != null ? keyword : "") + "' placeholder='Tìm theo Mã SV, Họ hoặc Tên...' style='max-width:300px;'") +
        		el("select", "name='lop' style='max-width:250px;'", filterLopOpts.toString()) +
        		el("button", "type='submit' class='btn btn-primary'", "Tìm kiếm") +
        		el("a", "href='/' class='btn btn-secondary'", "Làm mới"));
        		StringBuilder sql = new StringBuilder("SELECT sv.MaSV, sv.Ho, sv.Ten, l.TenLop, sv.CongTy FROM SinhVien sv LEFT JOIN Lop l ON sv.MaLop = l.MaLop WHERE 1=1 ");
        		if (keyword != null && !keyword.trim().isEmpty()) sql.append("AND (sv.MaSV LIKE ? OR sv.Ho LIKE ? OR sv.Ten LIKE ?) ");
        		if (filterLop != null && !filterLop.trim().isEmpty()) sql.append("AND sv.MaLop = ? ");
        		sql.append("ORDER BY sv.MaSV");
        		PreparedStatement ps = conn.prepareStatement(sql.toString());
        		int idx = 1;
        		if (keyword != null && !keyword.trim().isEmpty()) {
        		String k = "%" + keyword.trim() + "%";
        		ps.setString(idx++, k);
        		ps.setString(idx++, k);
        		ps.setString(idx++, k);
        		}
        		if (filterLop != null && !filterLop.trim().isEmpty()) {
        		ps.setString(idx++, filterLop.trim());
        		}
        		ResultSet rs = ps.executeQuery();
        		StringBuilder rows = new StringBuilder(el("tr", "",
        		el("th", "", "Mã SV") + el("th", "", "Họ đệm") + el("th", "", "Tên") +
        		el("th", "", "Lớp học") + el("th", "", "Công ty thực tập") + el("th", "", "Thao tác")));
        		boolean hasData = false;
        		while (rs.next()) {
        		hasData = true;
        		String maSV = rs.getString("MaSV");
        		String tenLop = rs.getString("TenLop");
        		String badgeLop = tenLop != null ? el("span", "class='badge'", tenLop) : el("span", "class='badge badge-warn'", "Chưa xếp lớp");
        		String actions = el("a", "class='btn btn-warning' href='/?edit=" + maSV + "'", "Sửa") + " " +
        				el("a", "class='btn btn-danger' href='/xoa-sv?masv=" + maSV + "'", "Xóa");

        		rows.append(el("tr", "",
        		el("td", "", el("b", "", maSV)) +
        		el("td", "", rs.getString("Ho")) +
        		el("td", "", rs.getString("Ten")) +
        		el("td", "", badgeLop) +
        		el("td", "", rs.getString("CongTy") != null ? rs.getString("CongTy") : "") +
        		el("td", "", actions)));
        		}
        		if (!hasData) {
        		rows.append(el("tr", "", el("td", "colspan='6' style='text-align:center; color:#888;'", "Không tìm thấy sinh viên nào phù hợp.")));
        		}
        		sb.append(el("div", "class='card'",
        		el("h2", "class='card-title'", "Hồ sơ Sinh viên toàn trường") +
        		filterForm +
        		el("table", "", rows.toString())));
        		} catch (SQLException e) {
        		sb.append(el("div", "class='card' style='color:red;'", "Lỗi Database: " + e.getMessage()));
        		}
        		sb.append(getFooter());
        		return sb.toString();
        		}
        		private static String renderTrangLop() {
        		StringBuilder sb = new StringBuilder(getHeader("lop"));
        		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
        		String formLop = el("form", "method='POST' action='/them-lop' class='form-grid'",
        		el("div", "class='form-group'", el("label", "", "Mã Lớp *") + emptyEl("input", "type='text' name='malop' placeholder='VD: L04' required")) +
        		el("div", "class='form-group'", el("label", "", "Tên Lớp *") + emptyEl("input", "type='text' name='tenlop' placeholder='VD: Khoa học dữ liệu 1' required")) +
        		el("div", "class='form-group'", el("label", "", "Khoa quản lý") + emptyEl("input", "type='text' name='khoa' placeholder='VD: CNTT'")) +
        		el("div", "class='form-group'", el("button", "type='submit' class='btn btn-success' style='width:100%'", "+ Tạo Lớp mới")));
        		sb.append(el("div", "class='card'", el("h2", "class='card-title'", "+ Mở Lớp học mới") + formLop));
        		StringBuilder rows = new StringBuilder(el("tr", "",
        		el("th", "", "Mã Lớp") + el("th", "", "Tên Lớp") + el("th", "", "Khoa") + el("th", "", "Sĩ số hiện tại") + el("th", "", "Thao tác")));
        		String sql = "SELECT l.MaLop, l.TenLop, l.Khoa, COUNT(sv.MaSV) AS SiSo FROM Lop l LEFT JOIN SinhVien sv ON l.MaLop = sv.MaLop GROUP BY l.MaLop, l.TenLop, l.Khoa ORDER BY l.MaLop";
        		ResultSet rs = conn.createStatement().executeQuery(sql);
        		while (rs.next()) {
        		String maLop = rs.getString("MaLop");
        		int siSo = rs.getInt("SiSo");
        		rows.append(el("tr", "",
        		el("td", "", el("b", "", maLop)) +
        		el("td", "", rs.getString("TenLop")) +
        		el("td", "", rs.getString("Khoa") != null ? rs.getString("Khoa") : "") +
        		el("td", "", el("span", "class='badge'", siSo + " sinh viên")) +
        		el("td", "", el("a", "class='btn btn-danger' href='/xoa-lop?malop=" + maLop + "'", "Xóa lớp"))));

        		}
        		sb.append(el("div", "class='card'", el("h2", "class='card-title'", "Danh sách các Lớp trong trường") + el("table", "", rows.toString())));
        		} catch (SQLException e) {
        		sb.append(el("div", "class='card' style='color:red;'", "Lỗi Database: " + e.getMessage()));
        		}
        		sb.append(getFooter());
        		return sb.toString();
        		}
        		private static void themSinhVien(String maSV, String ho, String ten, String congTy, String maLop) {
        		String sql = "INSERT INTO SinhVien (MaSV, Ho, Ten, CongTy, MaLop) VALUES (?, ?, ?, ?, ?)";
        		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        		PreparedStatement ps = conn.prepareStatement(sql)) {
        		ps.setString(1, maSV);
        		ps.setString(2, ho);
        		ps.setString(3, ten);
        		ps.setString(4, congTy);
        		ps.setString(5, (maLop == null || maLop.isEmpty()) ? null : maLop);
        		ps.executeUpdate();
        		} catch (SQLException e) { e.printStackTrace(); }
        		}
        		private static void capNhatSinhVien(String maSV, String ho, String ten, String congTy, String maLop) {
        		String sql = "UPDATE SinhVien SET Ho = ?, Ten = ?, CongTy = ?, MaLop = ? WHERE MaSV = ?";
        		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        		PreparedStatement ps = conn.prepareStatement(sql)) {
        		ps.setString(1, ho);
        		ps.setString(2, ten);
        		ps.setString(3, congTy);
        		ps.setString(4, (maLop == null || maLop.isEmpty()) ? null : maLop);
        		ps.setString(5, maSV);
        		ps.executeUpdate();
        		} catch (SQLException e) { e.printStackTrace(); }
        		}
        		private static void xoaSinhVien(String maSV) {
        		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        		PreparedStatement ps = conn.prepareStatement("DELETE FROM SinhVien WHERE MaSV = ?")) {
        		ps.setString(1, maSV);
        		ps.executeUpdate();
        		} catch (SQLException e) { e.printStackTrace(); }
        		}
        		private static void themLop(String maLop, String tenLop, String khoa) {
        		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        		PreparedStatement ps = conn.prepareStatement("INSERT INTO Lop (MaLop, TenLop, Khoa) VALUES (?, ?, ?)")) {
        		ps.setString(1, maLop);
        		ps.setString(2, tenLop);
        		ps.setString(3, khoa);
        		ps.executeUpdate();
        		} catch (SQLException e) { e.printStackTrace(); }
        		}
        		private static void xoaLop(String maLop) {
        		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        		PreparedStatement ps = conn.prepareStatement("DELETE FROM Lop WHERE MaLop = ?")) {
        		ps.setString(1, maLop);
        		ps.executeUpdate();
        		} catch (SQLException e) { e.printStackTrace(); }
        		}
        		private static void guiPhanHoiHTML(HttpExchange exchange, String html) throws IOException {
        		byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        		exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        		exchange.sendResponseHeaders(200, bytes.length);
        		try (OutputStream os = exchange.getResponseBody()) {
        		os.write(bytes);
        		}
        		}
        		private static void chuyenHuong(HttpExchange exchange, String location) throws IOException {
        		exchange.getResponseHeaders().set("Location", location);
        		exchange.sendResponseHeaders(302, -1);
        		exchange.close();
        		}
        		private static Map<String, String> parseForm(String formData) {
        		Map<String, String> map = new HashMap<>();
        		if (formData == null || formData.isEmpty()) return map;
        		for (String pair : formData.split("&")) {
        		int eqIdx = pair.indexOf('=');
        		if (eqIdx > 0) {
        		String key = URLDecoder.decode(pair.substring(0, eqIdx), StandardCharsets.UTF_8);
        		String val = URLDecoder.decode(pair.substring(eqIdx + 1), StandardCharsets.UTF_8);
        		map.put(key, val);
        		}
        		}
        		return map;
        		}
        		private static Map<String, String> parseQuery(String rawQuery) {
        		return parseForm(rawQuery);
        		}
        		}

	