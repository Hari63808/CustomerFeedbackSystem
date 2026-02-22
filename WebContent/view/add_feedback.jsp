<html>
<head>
<title>Add Feedback</title>
</head>
<body>

<h2>Add Customer Feedback</h2>

<form action="../AddFeedbackServlet" method="post">

Name:<br>
<input type="text" name="customername" required><br><br>

Email:<br>
<input type="email" name="email" required><br><br>

Rating:<br>
<input type="number" name="rating" min="1" max="5" required><br><br>

Comments:<br>
<textarea name="comments" required></textarea><br><br>

<input type="submit" value="Submit Feedback">

</form>

<br>

<a href="view_feedbacks.jsp">View All Feedbacks</a>

</body>
</html>