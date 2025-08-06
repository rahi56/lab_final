package com.example.banglaquiz.servlets;

import com.example.banglaquiz.daos.QuestionDAO;
import com.example.banglaquiz.entities.Player;
import com.example.banglaquiz.entities.Question;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import jakarta.inject.Inject;
import java.io.IOException;
import java.util.List;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {
    @Inject
    private QuestionDAO questionDAO;

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // 1. Verify valid session
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("player") == null) {
            res.sendRedirect("index.jsp");
            return;
        }

        // 2. Get 5 random Bangla arithmetic questions
        List<Question> questions = questionDAO.getRandomQuestions(5, "Bangla", "Arithmetic");

        // 3. Store in session
        session.setAttribute("questions", questions);
        session.setAttribute("currentQuestionIndex", 0);
        session.setAttribute("score", 0);

        // 4. Show first question
        req.getRequestDispatcher("quiz.jsp").forward(req, res);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        // Handle answer submission (see next step)
    }
}