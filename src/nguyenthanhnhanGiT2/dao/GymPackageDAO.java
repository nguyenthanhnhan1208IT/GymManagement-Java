
package nguyenthanhnhanGiT2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import nguyenthanhnhanGiT2.DBConnection;
import nguyenthanhnhanGiT2.entity.GymPackage;

public class GymPackageDAO {

    // 1. Lấy toàn bộ gói tập
    public List<GymPackage> getAll() {

        List<GymPackage> list = new ArrayList<>();

        String sql = "SELECT * FROM gym_packages";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                GymPackage p = new GymPackage(
                    rs.getInt("package_id"),
                    rs.getString("package_name"),
                    rs.getInt("duration"),
                    rs.getDouble("price"),
                    rs.getString("description")
                );

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 2. Thêm gói tập
    public boolean insert(GymPackage p) {

        String sql = "INSERT INTO gym_packages "
                + "(package_name, duration, price, description) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getPackageName());
            ps.setInt(2, p.getDuration());
            ps.setDouble(3, p.getPrice());
            ps.setString(4, p.getDescription());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. Sửa gói tập
    public boolean update(GymPackage p) {

        String sql = "UPDATE gym_packages SET "
                + "package_name = ?, duration = ?, "
                + "price = ?, description = ? "
                + "WHERE package_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getPackageName());
            ps.setInt(2, p.getDuration());
            ps.setDouble(3, p.getPrice());
            ps.setString(4, p.getDescription());
            ps.setInt(5, p.getPackageId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. Xóa gói tập
    public boolean delete(int id) {

        String sql = "DELETE FROM gym_packages WHERE package_id = ?";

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
