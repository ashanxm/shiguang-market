package com.secondhand.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.secondhand.bean.Messages;
import com.secondhand.util.DBUtil;

/** 留言数据访问类 */
public class MessageDao {

    /** 发表留言 */
    public boolean add(int goodsId, String sno, String content) {
        String sql = "INSERT INTO Messages(goodsId,sno,content) VALUES(?,?,?)";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId); ps.setString(2, sno); ps.setString(3, content);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
        finally { DBUtil.close(conn, ps); }
    }

    /** 卖家回复留言 */
    public boolean reply(int msgId, String reply) {
        String sql = "UPDATE Messages SET reply=? WHERE msgId=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, reply); ps.setInt(2, msgId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
        finally { DBUtil.close(conn, ps); }
    }

    /** 查询某商品的留言（含留言人姓名，时间倒序） */
    public List<Messages> findByGoods(int goodsId) {
        List<Messages> list = new ArrayList<Messages>();
        String sql = "SELECT m.*, u.name AS userName FROM Messages m "
                   + "LEFT JOIN Users u ON m.sno=u.sno WHERE m.goodsId=? ORDER BY m.msgTime DESC";
        Connection conn = null; PreparedStatement ps = null; ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, goodsId);
            rs = ps.executeQuery();
            while (rs.next()) {
                Messages m = new Messages();
                m.setMsgId(rs.getInt("msgId"));
                m.setSno(rs.getString("sno"));
                m.setGoodsId(rs.getInt("goodsId"));
                m.setContent(rs.getString("content"));
                m.setMsgTime(rs.getTimestamp("msgTime"));
                m.setReply(rs.getString("reply"));
                m.setUserName(rs.getString("userName"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        finally { DBUtil.close(conn, ps, rs); }
        return list;
    }

    /** 删除留言 */
    public boolean delete(int msgId) {
        String sql = "DELETE FROM Messages WHERE msgId=?";
        Connection conn = null; PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, msgId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
        finally { DBUtil.close(conn, ps); }
    }
}
