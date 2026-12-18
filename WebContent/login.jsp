<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="登录 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content form-box">
    <div class="auth-head">
      <div class="auth-badge">♻</div>
      <h2>欢迎回来</h2>
      <p>登录后可发布闲置、收藏心仪宝贝、在线交易</p>
    </div>
    <c:if test="${not empty msg}"><div class="msg">${msg}</div></c:if>
    <c:if test="${param.registered == '1'}"><div class="msg msg-ok">注册成功，请登录</div></c:if>
    <form method="post" action="<%=request.getContextPath()%>/LoginServlet">
      <div class="form-group"><label>学号</label><input type="text" name="sno" required placeholder="请输入学号"></div>
      <div class="form-group"><label>密码</label><input type="password" name="password" required placeholder="请输入密码"></div>
      <button class="btn btn-block" type="submit">登 录</button>
    </form>
    <p class="auth-foot">还没有账号？<a href="<%=request.getContextPath()%>/register.jsp">立即注册</a></p>
  </div>
</div>
<%@ include file="footer.jsp" %>
