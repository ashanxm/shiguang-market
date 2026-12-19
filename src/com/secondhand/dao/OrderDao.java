package com.secondhand.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.secondhand.bean.Orders;
import com.secondhand.util.DBUtil;

/** 订单数据访问类，核心是下单与状态流转的事务处理 */
public class OrderDao {

    /**
     * 下单核心算法（附录D 2.4）：
     * 在同一事务中完成"校验商品 → 生成订单 → 更新商品状态"，
     * 任一步失败即回滚，保证数据一致。
     */
    public boolean createOrder(int goodsId, String buyer) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false);   // 开启事务

            // 1. 查询商品状态与卖家（FOR UPDATE 行级加锁，防止两个买家并发下单同一商品）
            ps = conn.prepareStatement("SELECT seller,status,price FROM Goods WHERE goodsId=? FOR UPDATE");
            ps.setInt(1, goodsId);
            rs = ps.executeQuery();
            if (!rs.next() || !"在售".equals(rs.getString("status"))
                    || rs.getString("seller").equals(buyer)) {
                conn.rollback();         // 非在售或自己买自己，回滚
                return false;
            }
            BigDecimal dealPrice = rs.getBigDecimal("price");

            // 2. 生成订单，初始状态"待确认"
            ps = conn.prepareStatement(
                "INSERT INTO Orders(goodsId,buyer,dealPrice,status,tradeType) VALUES(?,?,?,'待确认','线下面交')");
            ps.setInt(1, goodsId);
            ps.setString(2, buyer);
            ps.setBigDecimal(3, dealPrice);
            ps.executeUpdate();

            // 3. 商品状态改为"待确认"
            ps = conn.prepareStatement("UPDATE Goods SET status='待确认' WHERE goodsId=?");
            ps.setInt(1, goodsId);
            ps.executeUpdate();

            conn.commit();               // 三步都成功才提交
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) {}
            return false;
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (SQLException e) {}
            DBUtil.close(conn, ps, rs);
        }
    }

    /** 卖家确认：订单→已成交，商品→已售（同一事务） */
    public boolean confirm(int orderId, String seller) {
        return changeWithTx(orderId, seller, "已成交", "已售");
    }

    /** 卖家取消：订单→已取消，商品→在售（同一事务） */
    public boolean cancel(int orderId, String seller) {
        return changeWithTx(orderId, seller, "已取消", "在售");
    }

    private boolean changeWithTx(int orderId, String seller, String orderStatus, String goodsStatus) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false);
            ps = conn.prepareStatement("SELECT goodsId FROM Orders WHERE orderId=? AND status='待确认'");
            ps.setInt(1, orderId);
            rs = ps.executeQuery();
            if (!rs.next()) { conn.rollback(); return false; }
            int goodsId = rs.getInt("goodsId");

            ps = conn.prepareStatement("UPDATE Orders SET status=? WHERE orderId=?");
            ps.setString(1, orderStatus);
            ps.setInt(2, orderId);
            ps.executeUpdate();

            ps = conn.prepareStatement("UPDATE Goods SET status=? WHERE goodsId=?");
            ps.setString(1, goodsStatus);
            ps.setInt(2, goodsId);
            ps.executeUpdate();

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) {}
            return false;
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (SQLException e) {}
            DBUtil.close(conn, ps, rs);
        }
    }

    /** 查询我的订单（买家视角） */
    public List<Orders> findByBuyer(String buyer) {
        String sql = "SELECT o.*, u.name AS buyerName, g.name AS goodsName, g.seller "
                   + "FROM Orders o LEFT JOIN Users u ON o.buyer=u.sno "
                   + "LEFT JOIN Goods g ON o.goodsId=g.goodsId WHERE o.buyer=? ORDER BY o.orderTime DESC";
        List<Orders> list = new ArrayList<Orders>();
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, buyer);
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToOrder(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 查询卖家的订单（待我确认） */
    public List<Orders> findBySeller(String seller) {
        String sql = "SELECT o.*, u.name AS buyerName, g.name AS goodsName, g.seller "
                   + "FROM Orders o LEFT JOIN Users u ON o.buyer=u.sno "
                   + "LEFT JOIN Goods g ON o.goodsId=g.goodsId WHERE g.seller=? ORDER BY o.orderTime DESC";
        List<Orders> list = new ArrayList<Orders>();
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, seller);
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToOrder(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 商品详情页显示的订单信息 */
    public List<Orders> findByGoods(int goodsId) {
        String sql = "SELECT o.*, u.name AS buyerName, g.name AS goodsName, g.seller "
                   + "FROM Orders o LEFT JOIN Users u ON o.buyer=u.sno "
                   + "LEFT JOIN Goods g ON o.goodsId=g.goodsId WHERE o.goodsId=? ORDER BY o.orderTime DESC";
        List<Orders> list = new ArrayList<Orders>();
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId);
            rs = ps.executeQuery();
            while (rs.next()) list.add(rowToOrder(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 统计累计成交金额 */
    public BigDecimal sumDealPrice() {
        String sql = "SELECT COALESCE(SUM(dealPrice),0) FROM Orders WHERE status='已成交'";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getBigDecimal(1);
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return BigDecimal.ZERO;
    }

    private Orders rowToOrder(ResultSet rs) throws SQLException {
        Orders o = new Orders();
        o.setOrderId(rs.getInt("orderId"));
        o.setGoodsId(rs.getInt("goodsId"));
        o.setBuyer(rs.getString("buyer"));
        o.setBuyerName(rs.getString("buyerName"));
        o.setGoodsName(rs.getString("goodsName"));
        o.setSeller(rs.getString("seller"));
        o.setDealPrice(rs.getBigDecimal("dealPrice"));
        o.setOrderTime(rs.getTimestamp("orderTime"));
        o.setStatus(rs.getString("status"));
        o.setTradeType(rs.getString("tradeType"));
        return o;
    }
}
