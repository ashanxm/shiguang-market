package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.secondhand.bean.Favorites;
import com.secondhand.util.DBUtil;

/** 收藏数据访问类 */
public class FavoriteDao {

    /** 添加收藏（防重复，附录D 2.5） */
    public boolean add(int goodsId, String sno) {
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement("SELECT COUNT(*) FROM Favorites WHERE goodsId=? AND sno=?");
            ps.setInt(1, goodsId); ps.setString(2, sno);
            rs = ps.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) return false;   // 已收藏

            ps = conn.prepareStatement("INSERT INTO Favorites(goodsId,sno) VALUES(?,?)");
            ps.setInt(1, goodsId); ps.setString(2, sno);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps, rs); }
    }

    /** 取消收藏 */
    public boolean remove(int goodsId, String sno) {
        String sql = "DELETE FROM Favorites WHERE goodsId=? AND sno=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId); ps.setString(2, sno);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
        finally { DBUtil.close(conn, ps); }
    }

    /** 是否已收藏 */
    public boolean exists(int goodsId, String sno) {
        String sql = "SELECT COUNT(*) FROM Favorites WHERE goodsId=? AND sno=?";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId); ps.setString(2, sno);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) {}
        finally { DBUtil.close(conn, ps, rs); }
        return false;
    }

    /** 我的收藏列表 */
    public List<Favorites> findBySno(String sno) {
        List<Favorites> list = new ArrayList<Favorites>();
        String sql = "SELECT f.*, g.name AS goodsName FROM Favorites f "
                   + "LEFT JOIN Goods g ON f.goodsId=g.goodsId WHERE f.sno=? ORDER BY f.favTime DESC";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, sno);
            rs = ps.executeQuery();
            while (rs.next()) {
                Favorites f = new Favorites();
                f.setFavId(rs.getInt("favId"));
                f.setSno(rs.getString("sno"));
                f.setGoodsId(rs.getInt("goodsId"));
                f.setGoodsName(rs.getString("goodsName"));
                f.setFavTime(rs.getTimestamp("favTime"));
                list.add(f);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }
}
