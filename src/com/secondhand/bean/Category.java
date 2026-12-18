package com.secondhand.bean;

/** 分类实体类，对应 Categories 表 */
public class Category {
    private int cateId;      // 分类编号（主键）
    private String cateName; // 分类名称
    private int parentId;    // 上级分类
    private int sortNo;      // 排序号

    public Category() {}

    public int getCateId() { return cateId; }
    public void setCateId(int cateId) { this.cateId = cateId; }
    public String getCateName() { return cateName; }
    public void setCateName(String cateName) { this.cateName = cateName; }
    public int getParentId() { return parentId; }
    public void setParentId(int parentId) { this.parentId = parentId; }
    public int getSortNo() { return sortNo; }
    public void setSortNo(int sortNo) { this.sortNo = sortNo; }
}
