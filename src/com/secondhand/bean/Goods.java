package com.secondhand.bean;

import java.math.BigDecimal;
import java.util.Date;

/** 商品实体类，对应 Goods 表 */
public class Goods {
    private int goodsId;        // 商品编号（主键）
    private String name;        // 物品名称
    private int cateId;         // 分类编号（外键）
    private String cateName;    // 分类名称（联表查询用，非表字段）
    private String sellerName;  // 卖家姓名（联表查询用，非表字段）
    private String description; // 描述
    private BigDecimal price;   // 价格
    private BigDecimal oldPrice;// 原价
    private String condition;   // 成色
    private String image;       // 图片路径
    private String status;      // 状态：待审核/在售/待确认/已售/下架
    private String seller;      // 发布人学号（外键）
    private Date pubTime;       // 发布时间
    private int viewCount;      // 浏览量

    public Goods() {}

    public int getGoodsId() { return goodsId; }
    public void setGoodsId(int goodsId) { this.goodsId = goodsId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getCateId() { return cateId; }
    public void setCateId(int cateId) { this.cateId = cateId; }
    public String getCateName() { return cateName; }
    public void setCateName(String cateName) { this.cateName = cateName; }
    public String getSellerName() { return sellerName; }
    public void setSellerName(String sellerName) { this.sellerName = sellerName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public BigDecimal getOldPrice() { return oldPrice; }
    public void setOldPrice(BigDecimal oldPrice) { this.oldPrice = oldPrice; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getSeller() { return seller; }
    public void setSeller(String seller) { this.seller = seller; }
    public Date getPubTime() { return pubTime; }
    public void setPubTime(Date pubTime) { this.pubTime = pubTime; }
    public int getViewCount() { return viewCount; }
    public void setViewCount(int viewCount) { this.viewCount = viewCount; }
}
