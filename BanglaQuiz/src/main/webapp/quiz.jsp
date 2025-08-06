<%@ page import="com.example.banglaquiz.entities.Question" %>
<%
    List<Question> questions = (List<Question>) session.getAttribute("questions");
    int currentIndex = (int) session.getAttribute("currentQuestionIndex");
    Question question = questions.get(currentIndex);
%>

<div class="question-container">
    <h3>প্রশ্ন <%= currentIndex + 1 %>:</h3>
    <p><%= question.getQuestionText() %></p>

    <form action="quiz" method="post">
        <input type="radio" name="answer" value="1" id="opt1">
        <label for="opt1">১. <%= question.getOption1() %></label><br>

        <input type="radio" name="answer" value="2" id="opt2">
        <label for="opt2">২. <%= question.getOption2() %></label><br>

        <input type="radio" name="answer" value="3" id="opt3">
        <label for="opt3">৩. <%= question.getOption3() %></label><br>

        <input type="radio" name="answer" value="4" id="opt4">
        <label for="opt4">৪. <%= question.getOption4() %></label><br>

        <input type="hidden" name="questionId" value="<%= question.getQuestionId() %>">
        <button type="submit">জমা দিন</button>
    </form>
</div>