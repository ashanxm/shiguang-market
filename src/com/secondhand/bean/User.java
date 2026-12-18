package com.secondhand.bean;

import java.util.Date;

/** 用户实体类，对应 Users 表 */
public class User {
    private String sno;      // 学号（主键）
    private String name;     // 姓名
    private String password; // 密码
    private String phone;    // 电话
    private String college;  // 学院
    private String role;     // 角色：学生/管理员
    private int credit;      // 信用分
    private Date regTime;    // 注册时间

    public User() {}

    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public int getCredit() { return credit; }
    public void setCredit(int credit) { this.credit = credit; }
    public Date getRegTime() { return regTime; }
    public void setRegTime(Date regTime) { this.regTime = regTime; }
}
