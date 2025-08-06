<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Bangla Quiz Login</title>
</head>
<body>
<h1>বাংলা কুইজে স্বাগতম</h1>
<% if (request.getAttribute("error") != null) { %>
<p style="color: red;"><%= request.getAttribute("error") %></p>
<% } %>
<form action="auth" method="post">
    স্টুডেন্ট আইডি: <input type="text" name="studentId" required>
    <button type="submit">প্রবেশ করুন</button>
</form>
</body>
</html>