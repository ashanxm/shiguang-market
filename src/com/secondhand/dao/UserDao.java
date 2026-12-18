package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.secondhand.bean.User;
import com.secondhand.util.DBUtil;

/** 用户数据访问类 */
public class UserDao {

    /** 按学号查询用户 */
    public User findBySno(String sno) {
        User u = null;
        String sql = "SELECT * FROM Users WHERE sno=?";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, sno);
            rs = ps.executeQuery();
            if (rs.next()) u = rowToUser(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return u;
    }

    /** 登录校验：返回用户对象，失败返回null */
    public User login(String sno, String password) {
        User u = findBySno(sno);
        if (u != null && u.getPassword().equals(password)) return u;
        return null;
    }

    /** 注册新用户，返回是否成功 */
    public boolean add(User u) {
        String sql = "INSERT INTO Users(sno,name,password,phone,college,role,credit) VALUES(?,?,?,?,?,?,100)";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getSno());
            ps.setString(2, u.getName());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getPhone());
            ps.setString(5, u.getCollege());
            ps.setString(6, "学生");
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps); }
    }

    /** 学号是否已存在 */
    public boolean exists(String sno) {
        return findBySno(sno) != null;
    }

    /** 查询全部用户（管理员用） */
    public List<User> findAll() {
        List<User> list = new ArrayList<User>();
        String sql = "SELECT * FROM Users ORDER BY regTime DESC";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToUser(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 删除用户（管理员用） */
    public boolean delete(String sno) {
        String sql = "DELETE FROM Users WHERE sno=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, sno);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps); }
    }

    private User rowToUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setSno(rs.getString("sno"));
        u.setName(rs.getString("name"));
        u.setPassword(rs.getString("password"));
        u.setPhone(rs.getString("phone"));
        u.setCollege(rs.getString("college"));
        u.setRole(rs.getString("role"));
        u.setCredit(rs.getInt("credit"));
        u.setRegTime(rs.getTimestamp("regTime"));
        return u;
    }
}
