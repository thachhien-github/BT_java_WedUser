package dao;

import model.User;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Thêm user
    public void insertUser(User user) {
        String sql = "INSERT INTO users(name, password, email, country) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getCountry());

            ps.executeUpdate();
            System.out.println("✅ Đã thêm user: " + user.getName());

        } catch (SQLException e) {
            System.err.println("❌ Lỗi khi thêm user: " + e.getMessage());
        }
    }

    // Lấy 1 user theo id
    public User selectUser(int id) {
        String sql = "SELECT * FROM users WHERE id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("password"),
                            rs.getString("email"),
                            rs.getString("country")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Lỗi khi lấy user id=" + id + ": " + e.getMessage());
        }
        return null;
    }

    // Lấy tất cả user
    public List<User> selectAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getString("country")
                ));
            }
            System.out.println("✅ Lấy danh sách user thành công! (Tổng: " + list.size() + ")");

        } catch (SQLException e) {
            System.err.println("❌ Lỗi khi lấy danh sách user: " + e.getMessage());
        }
        return list;
    }

    // Cập nhật user
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET name=?, password=?, email=?, country=? WHERE id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getCountry());
            ps.setInt(5, user.getId());

            boolean updated = ps.executeUpdate() > 0;
            if (updated) {
                System.out.println("✅ Đã cập nhật user id=" + user.getId());
            }
            return updated;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi khi cập nhật user id=" + user.getId() + ": " + e.getMessage());
        }
        return false;
    }

    // Xóa user
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            boolean deleted = ps.executeUpdate() > 0;
            if (deleted) {
                System.out.println("✅ Đã xóa user id=" + id);
            }
            return deleted;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi khi xóa user id=" + id + ": " + e.getMessage());
        }
        return false;
    }
}
