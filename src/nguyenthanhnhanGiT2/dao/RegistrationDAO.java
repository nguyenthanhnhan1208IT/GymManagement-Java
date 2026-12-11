package nguyenthanhnhanGiT2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import nguyenthanhnhanGiT2.DBConnection;
import nguyenthanhnhanGiT2.entity.Registration;

public class RegistrationDAO {

    // 1. Lấy danh sách đăng ký
    public List<Registration> getAll() {
        List<Registration> list = new ArrayList<>();

        String sql = "SELECT r.registration_id, r.member_id, r.package_id, "
                   + "r.start_date, r.end_date, "
                   + "m.full_name, p.package_name "
                   + "FROM registrations r "
                   + "JOIN members m ON r.member_id = m.member_id "
                   + "JOIN packages p ON r.package_id = p.package_id "
                   + "ORDER BY r.registration_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Registration r = new Registration(
                    rs.getInt("registration_id"),
                    rs.getInt("member_id"),
                    rs.getInt("package_id"),
                    rs.getDate("start_date"),
                    rs.getDate("end_date"),
                    rs.getString("full_name"),
                    rs.getString("package_name")
                );
                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 2. Thêm đăng ký
    public boolean insert(Registration r) {
        String sql = "INSERT INTO registrations "
                   + "(member_id, package_id, start_date, end_date) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.getMemberId());
            ps.setInt(2, r.getPackageId());
            ps.setDate(3, r.getStartDate());
            ps.setDate(4, r.getEndDate());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. Sửa đăng ký
    public boolean update(Registration r) {
        String sql = "UPDATE registrations SET "
                   + "member_id = ?, package_id = ?, "
                   + "start_date = ?, end_date = ? "
                   + "WHERE registration_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.getMemberId());
            ps.setInt(2, r.getPackageId());
            ps.setDate(3, r.getStartDate());
            ps.setDate(4, r.getEndDate());
            ps.setInt(5, r.getRegistrationId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. Xóa đăng ký
    public boolean delete(int id) {
        String sql = "DELETE FROM registrations "
                   + "WHERE registration_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}