package com.example.banglaquiz.servlets;

import com.example.banglaquiz.daos.PlayerDAO;
import com.example.banglaquiz.entities.Player;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import jakarta.inject.Inject;
import java.io.IOException;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    @Inject
    private PlayerDAO playerDAO;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String studentId = req.getParameter("studentId").trim().toUpperCase();

        // 1. Validate ID format (IT + 5 digits)
        if (!studentId.matches("^IT\\d{5}$")) {
            req.setAttribute("error", "Invalid format! Use IT followed by 5 digits (e.g., IT22031)");
            req.getRequestDispatcher("index.jsp").forward(req, res);
            return;
        }

        // 2. Check if ID exists in database
        Player player = playerDAO.findById(studentId);
        if (player == null) {
            req.setAttribute("error", "This ID is not registered");
            req.getRequestDispatcher("index.jsp").forward(req, res);
            return;
        }

        // 3. Store player in session and proceed to quiz
        HttpSession session = req.getSession();
        session.setAttribute("player", player);
        res.sendRedirect("quiz");
    }
}