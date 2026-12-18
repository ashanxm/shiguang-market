package com.secondhand.bean;

import java.util.Date;

/** 收藏实体类，对应 Favorites 表 */
public class Favorites {
    private int favId;      // 收藏编号（主键）
    private String sno;     // 学号（外键）
    private int goodsId;    // 商品编号（外键）
    private Date favTime;   // 收藏时间
    private String goodsName; // 商品名称（联表查询用）

    public Favorites() {}

    public int getFavId() { return favId; }
    public void setFavId(int favId) { this.favId = favId; }
    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }
    public int getGoodsId() { return goodsId; }
    public void setGoodsId(int goodsId) { this.goodsId = goodsId; }
    public Date getFavTime() { return favTime; }
    public void setFavTime(Date favTime) { this.favTime = favTime; }
    public String getGoodsName() { return goodsName; }
    public void setGoodsName(String goodsName) { this.goodsName = goodsName; }
}
