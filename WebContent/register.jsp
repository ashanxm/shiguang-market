<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="注册 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content form-box">
    <div class="auth-head">
      <div class="auth-badge">♻</div>
      <h2>加入校园二手</h2>
      <p>让闲置流动起来，淘到属于你的好物</p>
    </div>
    <c:if test="${not empty msg}"><div class="msg">${msg}</div></c:if>
    <form method="post" action="<%=request.getContextPath()%>/RegisterServlet">
      <div class="form-group"><label>学号</label><input type="text" name="sno" required placeholder="请输入学号"></div>
      <div class="form-group"><label>姓名</label><input type="text" name="name" required placeholder="请输入姓名"></div>
      <div class="form-group"><label>密码</label><input type="password" name="password" required placeholder="请输入密码"></div>
      <div class="form-group"><label>电话</label><input type="text" name="phone" placeholder="请输入电话（选填）"></div>
      <div class="form-group"><label>学院</label><input type="text" name="college" placeholder="请输入学院（选填）"></div>
      <button class="btn btn-block" type="submit">注 册</button>
    </form>
    <p class="auth-foot">已有账号？<a href="<%=request.getContextPath()%>/login.jsp">去登录</a></p>
  </div>
</div>
<%@ include file="footer.jsp" %>
