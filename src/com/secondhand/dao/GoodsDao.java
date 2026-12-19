package com.secondhand.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.secondhand.bean.Goods;
import com.secondhand.util.DBUtil;
import com.secondhand.util.Page;

/** 商品数据访问类 */
public class GoodsDao {

    /** 分页查询在售商品，支持关键词与分类筛选 */
    public List<Goods> findByPage(String keyword, int cateId, BigDecimal minPrice, BigDecimal maxPrice, Page page) {
        List<Goods> list = new ArrayList<Goods>();
        StringBuffer sql = new StringBuffer(
            "SELECT g.*, c.cateName, u.name AS sellerName FROM Goods g "
            + "LEFT JOIN Categories c ON g.cateId=c.cateId "
            + "LEFT JOIN Users u ON g.seller=u.sno WHERE g.status='在售'");
        if (keyword != null && !keyword.trim().isEmpty()) sql.append(" AND (g.name LIKE ? OR g.description LIKE ?)");
        if (cateId > 0) sql.append(" AND g.cateId=?");
        if (minPrice != null) sql.append(" AND g.price>=?");
        if (maxPrice != null) sql.append(" AND g.price<=?");
        sql.append(" ORDER BY g.pubTime DESC LIMIT ?,?");

        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            int idx = 1;
            if (keyword != null && !keyword.trim().isEmpty()) { ps.setString(idx++, "%" + keyword + "%"); ps.setString(idx++, "%" + keyword + "%"); }
            if (cateId > 0) ps.setInt(idx++, cateId);
            if (minPrice != null) ps.setBigDecimal(idx++, minPrice);
            if (maxPrice != null) ps.setBigDecimal(idx++, maxPrice);
            ps.setInt(idx++, page.getStart());
            ps.setInt(idx++, page.getPageSize());
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToGoods(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 统计符合筛选条件的在售商品总数 */
    public int count(String keyword, int cateId, BigDecimal minPrice, BigDecimal maxPrice) {
        StringBuffer sql = new StringBuffer("SELECT COUNT(*) FROM Goods WHERE status='在售'");
        if (keyword != null && !keyword.trim().isEmpty()) sql.append(" AND (name LIKE ? OR description LIKE ?)");
        if (cateId > 0) sql.append(" AND cateId=?");
        if (minPrice != null) sql.append(" AND price>=?");
        if (maxPrice != null) sql.append(" AND price<=?");
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            int idx = 1;
            if (keyword != null && !keyword.trim().isEmpty()) { ps.setString(idx++, "%" + keyword + "%"); ps.setString(idx++, "%" + keyword + "%"); }
            if (cateId > 0) ps.setInt(idx++, cateId);
            if (minPrice != null) ps.setBigDecimal(idx++, minPrice);
            if (maxPrice != null) ps.setBigDecimal(idx++, maxPrice);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return 0;
    }

    /** 按状态查询商品（后台审核区使用） */
    public List<Goods> findByStatus(String status) {
        List<Goods> list = new ArrayList<Goods>();
        String sql = "SELECT g.*, c.cateName, u.name AS sellerName FROM Goods g "
                   + "LEFT JOIN Categories c ON g.cateId=c.cateId "
                   + "LEFT JOIN Users u ON g.seller=u.sno WHERE g.status=? ORDER BY g.pubTime DESC";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToGoods(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 按编号查询商品（含分类名与卖家名） */
    public Goods findById(int goodsId) {
        Goods g = null;
        String sql = "SELECT g.*, c.cateName, u.name AS sellerName FROM Goods g "
                   + "LEFT JOIN Categories c ON g.cateId=c.cateId "
                   + "LEFT JOIN Users u ON g.seller=u.sno WHERE g.goodsId=?";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId);
            rs = ps.executeQuery();
            if (rs.next()) g = rowToGoods(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return g;
    }

    /** 发布商品 */
    public boolean add(Goods g) {
        String sql = "INSERT INTO Goods(name,cateId,description,price,oldPrice,`condition`,image,status,seller)"
                   + " VALUES(?,?,?,?,?,?,?,'待审核',?)";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, g.getName());
            ps.setInt(2, g.getCateId());
            ps.setString(3, g.getDescription());
            ps.setBigDecimal(4, g.getPrice());
            ps.setBigDecimal(5, g.getOldPrice());
            ps.setString(6, g.getCondition());
            ps.setString(7, g.getImage());
            ps.setString(8, g.getSeller());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps); }
    }

    /** 修改商品（卖家改价、改信息） */
    public boolean update(Goods g) {
        String sql = "UPDATE Goods SET name=?,cateId=?,description=?,price=?,oldPrice=?,`condition`=?,image=? WHERE goodsId=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, g.getName());
            ps.setInt(2, g.getCateId());
            ps.setString(3, g.getDescription());
            ps.setBigDecimal(4, g.getPrice());
            ps.setBigDecimal(5, g.getOldPrice());
            ps.setString(6, g.getCondition());
            ps.setString(7, g.getImage());
            ps.setInt(8, g.getGoodsId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps); }
    }

    /** 下架商品 */
    public boolean offShelf(int goodsId) {
        return changeStatus(goodsId, "下架");
    }

    /** 修改商品状态 */
    public boolean changeStatus(int goodsId, String status) {
        String sql = "UPDATE Goods SET status=? WHERE goodsId=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, goodsId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps); }
    }

    /** 增加浏览量 */
    public void addViewCount(int goodsId) {
        String sql = "UPDATE Goods SET viewCount=viewCount+1 WHERE goodsId=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId);
            ps.executeUpdate();
        } catch (SQLException e) {}
        finally { DBUtil.close(conn, ps); }
    }

    /** 查询某用户发布的商品 */
    public List<Goods> findBySeller(String seller) {
        List<Goods> list = new ArrayList<Goods>();
        String sql = "SELECT g.*, c.cateName, u.name AS sellerName FROM Goods g "
                   + "LEFT JOIN Categories c ON g.cateId=c.cateId "
                   + "LEFT JOIN Users u ON g.seller=u.sno WHERE g.seller=? ORDER BY g.pubTime DESC";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, seller);
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToGoods(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 按分类统计在售数量（后台统计） */
    public int countByCate(int cateId) {
        String sql = "SELECT COUNT(*) FROM Goods WHERE status='在售' AND cateId=?";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, cateId);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return 0;
    }

    /** 热门商品排行（按浏览量） */
    public List<Goods> findHot(int limit) {
        List<Goods> list = new ArrayList<Goods>();
        String sql = "SELECT g.*, c.cateName, u.name AS sellerName FROM Goods g "
                   + "LEFT JOIN Categories c ON g.cateId=c.cateId "
                   + "LEFT JOIN Users u ON g.seller=u.sno "
                   + "WHERE g.status='在售' ORDER BY g.viewCount DESC LIMIT ?";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToGoods(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    private Goods rowToGoods(ResultSet rs) throws SQLException {
        Goods g = new Goods();
        g.setGoodsId(rs.getInt("goodsId"));
        g.setName(rs.getString("name"));
        g.setCateId(rs.getInt("cateId"));
        g.setCateName(rs.getString("cateName"));
        g.setSellerName(rs.getString("sellerName"));
        g.setDescription(rs.getString("description"));
        g.setPrice(rs.getBigDecimal("price"));
        g.setOldPrice(rs.getBigDecimal("oldPrice"));
        g.setCondition(rs.getString("condition"));
        g.setImage(rs.getString("image"));
        g.setStatus(rs.getString("status"));
        g.setSeller(rs.getString("seller"));
        g.setPubTime(rs.getTimestamp("pubTime"));
        g.setViewCount(rs.getInt("viewCount"));
        return g;
    }
}
