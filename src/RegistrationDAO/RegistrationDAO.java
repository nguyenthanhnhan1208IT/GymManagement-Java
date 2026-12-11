ackage RegistrationDAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import javap.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class RegistrationDAO {

    // Sửa thông tin kết nối cho khớp với CSDL của bạn
    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/gym_db";
        String user = "root";
        String pass = "Nhan211280@px123";
        return DriverManager.getConnection(url, user, pass);
    }

    public boolean insertRegistration(PackageRegistration reg) {
        String sql = "INSERT INTO registrations (member_id, package_id, start_date, end_date, total_price, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, reg.getMemberId());
            ps.setInt(2, reg.getPackageId());
            ps.setDate(3, Date.valueOf(reg.getStartDate()));
            ps.setDate(4, Date.valueOf(reg.getEndDate()));
            ps.setDouble(5, reg.getTotalPrice());
            ps.setString(6, reg.getStatus());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<PackageRegistration> getAllRegistrations() {
        List<PackageRegistration> list = new ArrayList<>();
        String sql = "SELECT r.registration_id, r.member_id, m.full_name, "
                   + "r.package_id, p.package_name, r.start_date, r.end_date, r.total_price, r.status "
                   + "FROM registrations r "
                   + "JOIN members m ON r.member_id = m.member_id "
                   + "JOIN packages p ON r.package_id = p.package_id "
                   + "ORDER BY r.registration_id DESC";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LocalDate start = rs.getDate("start_date").toLocalDate();
                LocalDate end = rs.getDate("end_date").toLocalDate();
                String status = end.isBefore(LocalDate.now()) ? "Hết hạn" : "Còn hạn";

                list.add(new PackageRegistration(
                    rs.getInt("registration_id"),
                    rs.getInt("member_id"),
                    rs.getString("full_name"),
                    rs.getInt("package_id"),
                    rs.getString("package_name"),
                    start,
                    end,
                    rs.getDouble("total_price"),
                    status
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean deleteRegistration(int registrationId) {
        String sql = "DELETE FROM registrations WHERE registration_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, registrationId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}