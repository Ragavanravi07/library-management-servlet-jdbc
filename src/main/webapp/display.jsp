<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.wipro.book.bean.BookBean" %>
<%@ page import="com.wipro.book.bean.AuthorBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Details</title>
</head>
<body>

<%
BookBean book = (BookBean) request.getAttribute("resultbook");

if(book != null){
%>

<h2>Book Details</h2>

ISBN : <%= book.getIsbn() %><br><br>

Book Name : <%= book.getBookName() %><br><br>

Author Name :
<%= book.getAuthor().getAuthorName() %><br><br>

Book Type : <%= book.getBookType() %><br><br>

Cost : <%= book.getCost() %><br><br>

<hr>

<%
} else {
%>

<h3>No Book Found</h3>

<%
}
%>

</body>
</html>