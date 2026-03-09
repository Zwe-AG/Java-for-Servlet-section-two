<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%@page import="java.util.Date" %>

<p>Hello!</p>
<p>こんにちは！</p>

<%out.println(new Date()); --%>

<%@include file="../footer.html" %>
