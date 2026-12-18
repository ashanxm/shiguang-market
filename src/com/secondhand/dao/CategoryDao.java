package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.secondhand.bean.Category;
import com.secondhand.util.DBUtil;

/** 分类数据访问类 */
public class CategoryDao {

    public List<Category> findAll() {
        List<Category> list = new ArrayList<Category>();
        String sql = "SELECT * FROM Categories ORDER BY sortNo, cateId";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Category c = new Category();
                c.setCateId(rs.getInt("cateId"));
                c.setCateName(rs.getString("cateName"));
                c.setParentId(rs.getInt("parentId"));
                c.setSortNo(rs.getInt("sortNo"));
                list.add(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    public boolean add(String cateName) {
        String sql = "INSERT INTO Categories(cateName,parentId,sortNo) VALUES(?,0,99)";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, cateName);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps); }
    }

    public boolean delete(int cateId) {
        String sql = "DELETE FROM Categories WHERE cateId=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, cateId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
        finally { DBUtil.close(conn, ps); }
    }
}
