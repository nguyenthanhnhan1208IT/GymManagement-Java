package nguyenthanhnhanGiT2.dao;





import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import nguyenthanhnhanGiT2.DBConnection;
import nguyenthanhnhanGiT2.entity.Member;

public class MemberDAO {

    // 1. Lấy danh sách tất cả hội viên
    public List<Member> getAll() {

        List<Member> list = new ArrayList<>();

        String sql = "SELECT * FROM members";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Member member = new Member(
                    rs.getInt("member_id"),
                    rs.getString("full_name"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("gender"),
                    rs.getDate("join_date")
                );

                list.add(member);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 2. Thêm hội viên
    public boolean insert(Member member) {

        String sql = "INSERT INTO members "
                + "(full_name, phone, email, gender, join_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, member.getFullName());
            ps.setString(2, member.getPhone());
            ps.setString(3, member.getEmail());
            ps.setString(4, member.getGender());
            ps.setDate(5, member.getJoinDate());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. Cập nhật hội viên
    public boolean update(Member member) {

        String sql = "UPDATE members SET "
                + "full_name = ?, phone = ?, email = ?, "
                + "gender = ?, join_date = ? "
                + "WHERE member_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, member.getFullName());
            ps.setString(2, member.getPhone());
            ps.setString(3, member.getEmail());
            ps.setString(4, member.getGender());
            ps.setDate(5, member.getJoinDate());
            ps.setInt(6, member.getMemberId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. Xóa hội viên
    public boolean delete(int memberId) {

        String sql = "DELETE FROM members WHERE member_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, memberId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

 // 5. Tìm kiếm hội viên theo tên hoặc số điện thoại
 public List<Member> search(String keyword) {

     List<Member> list = new ArrayList<>();

     String sql = "SELECT * FROM members "
             + "WHERE full_name LIKE ? OR phone LIKE ?";

     try (Connection conn = DBConnection.getConnection();
          PreparedStatement ps = conn.prepareStatement(sql)) {

         ps.setString(1, "%" + keyword + "%");
         ps.setString(2, "%" + keyword + "%");

         ResultSet rs = ps.executeQuery();

         while (rs.next()) {

             Member member = new Member(
                     rs.getInt("member_id"),
                     rs.getString("full_name"),
                     rs.getString("phone"),
                     rs.getString("email"),
                     rs.getString("gender"),
                     rs.getDate("join_date")
             );

             list.add(member);
         }

     } catch (Exception e) {
         e.printStackTrace();
     }

     return list;
 }
}


