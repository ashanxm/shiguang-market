<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="提示 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content" style="text-align:center;padding:60px">
    <h2 style="border:none;color:#c55a11">操作提示</h2>
    <p style="margin:20px 0;color:#666">${msg != null ? msg : '操作失败，请重试'}</p>
    <a class="btn" href="<%=request.getContextPath()%>/index.jsp">返回首页</a>
  </div>
</div>
<%@ include file="footer.jsp" %>
