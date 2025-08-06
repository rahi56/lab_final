<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>বাংলা অংক কুইজ</title>
    <style>
        body {
            font-family: "Siyam Rupali", Arial, sans-serif; /* Bangla font */
            text-align: center;
            margin-top: 50px;
            background-color: #f0f8ff;
        }
        .container {
            width: 400px;
            margin: 0 auto;
            padding: 20px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        input[type="text"] {
            width: 200px;
            padding: 8px;
            margin: 10px 0;
        }
        button {
            background-color: #4CAF50;
            color: white;
            padding: 10px 15px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>বাংলা অংক কুইজে স্বাগতম</h1>
    <form action="auth" method="post">
        <label for="studentId">আপনার স্টুডেন্ট আইডি লিখুন:</label><br>
        <input type="text" id="studentId" name="studentId" required><br>
        <button type="submit">কুইজ শুরু করুন</button>
    </form>
</div>
</body>
</html>