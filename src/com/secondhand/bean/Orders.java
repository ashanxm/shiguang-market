package com.secondhand.bean;

import java.math.BigDecimal;
import java.util.Date;

/** 订单实体类，对应 Orders 表 */
public class Orders {
    private int orderId;        // 订单编号（主键）
    private int goodsId;        // 商品编号（外键）
    private String buyer;       // 买家学号（外键）
    private String buyerName;   // 买家姓名（联表查询用）
    private String goodsName;   // 商品名称（联表查询用）
    private String seller;      // 卖家学号（联表查询用）
    private BigDecimal dealPrice;// 成交价
    private Date orderTime;     // 下单时间
    private String status;      // 待确认/已成交/已取消
    private String tradeType;   // 交易方式

    public Orders() {}

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getGoodsId() { return goodsId; }
    public void setGoodsId(int goodsId) { this.goodsId = goodsId; }
    public String getBuyer() { return buyer; }
    public void setBuyer(String buyer) { this.buyer = buyer; }
    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String buyerName) { this.buyerName = buyerName; }
    public String getGoodsName() { return goodsName; }
    public void setGoodsName(String goodsName) { this.goodsName = goodsName; }
    public String getSeller() { return seller; }
    public void setSeller(String seller) { this.seller = seller; }
    public BigDecimal getDealPrice() { return dealPrice; }
    public void setDealPrice(BigDecimal dealPrice) { this.dealPrice = dealPrice; }
    public Date getOrderTime() { return orderTime; }
    public void setOrderTime(Date orderTime) { this.orderTime = orderTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTradeType() { return tradeType; }
    public void setTradeType(String tradeType) { this.tradeType = tradeType; }
}
