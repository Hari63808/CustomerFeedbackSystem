package com.feedback.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.feedback.dao.FeedbackDAO;
import com.feedback.dao.FeedbackDAOImpl;

@WebServlet("/DeleteFeedbackServlet")
public class DeleteFeedbackServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        FeedbackDAO dao = new FeedbackDAOImpl();

        dao.deleteFeedback(id);

        response.sendRedirect("view/view_feedbacks.jsp");
    }
}