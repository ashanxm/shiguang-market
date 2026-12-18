package com.secondhand.bean;

import java.util.Date;

/** 留言实体类，对应 Messages 表 */
public class Messages {
    private int msgId;      // 留言编号（主键）
    private String sno;     // 留言人学号（外键）
    private int goodsId;    // 商品编号（外键）
    private String content; // 内容
    private Date msgTime;   // 留言时间
    private String reply;   // 回复内容
    private String userName;// 留言人姓名（联表查询用）

    public Messages() {}

    public int getMsgId() { return msgId; }
    public void setMsgId(int msgId) { this.msgId = msgId; }
    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }
    public int getGoodsId() { return goodsId; }
    public void setGoodsId(int goodsId) { this.goodsId = goodsId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Date getMsgTime() { return msgTime; }
    public void setMsgTime(Date msgTime) { this.msgTime = msgTime; }
    public String getReply() { return reply; }
    public void setReply(String reply) { this.reply = reply; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
}
