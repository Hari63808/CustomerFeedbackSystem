<%
String id = request.getParameter("id");
String name = request.getParameter("name");
String email = request.getParameter("email");
String rating = request.getParameter("rating");
String comments = request.getParameter("comments");
%>

<html>
<head>
<title>Edit Feedback</title>
</head>

<body>

<h2>Edit Feedback</h2>

<form action="../UpdateFeedbackServlet" method="post">

<input type="hidden" name="id" value="<%=id%>">

Name:<br>
<input type="text" name="customername" value="<%=name%>" required><br>

Email:<br>
<input type="email" name="email" value="<%=email%>" required><br>

Rating:<br>
<input type="number" name="rating" value="<%=rating%>" required><br>

Comments:<br>
<textarea name="comments" required><%=comments%></textarea><br><br>

<input type="submit" value="Update Feedback">

</form>

</body>
</html>