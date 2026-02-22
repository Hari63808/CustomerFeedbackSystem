<%@ page import="java.util.List" %>
<%@ page import="com.feedback.dao.FeedbackDAO" %>
<%@ page import="com.feedback.dao.FeedbackDAOImpl" %>
<%@ page import="com.feedback.model.Feedback" %>

<html>
<head>
<title>View Feedbacks</title>
</head>
<body>

<h2>All Customer Feedbacks</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Rating</th>
<th>Comments</th>
<th>Delete</th>
<th>Update</th>
</tr>

<%
FeedbackDAO dao = new FeedbackDAOImpl();

List<Feedback> list = dao.getAllFeedbacks();

for(Feedback fb : list) {
%>

<tr>

<td><%= fb.getFeedbackid() %></td>
<td><%= fb.getCustomername() %></td>
<td><%= fb.getEmail() %></td>
<td><%= fb.getRating() %></td>
<td><%= fb.getComments() %></td>
<td>
<a href="../DeleteFeedbackServlet?id=<%= fb.getFeedbackid() %>">Delete</a>
</td>
<td>
<a href="edit_feedback.jsp?id=<%= fb.getFeedbackid() %>&name=<%= fb.getCustomername() %>&email=<%= fb.getEmail() %>&rating=<%= fb.getRating() %>&comments=<%= fb.getComments() %>">
Update
</a>
</td>

</tr>

<%
}
%>

</table>

<br>

<a href="add_feedback.jsp">Add New Feedback</a>

</body>
</html>