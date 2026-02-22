package com.feedback.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.feedback.dao.FeedbackDAO;
import com.feedback.dao.FeedbackDAOImpl;
import com.feedback.model.Feedback;

@WebServlet("/UpdateFeedbackServlet")
public class UpdateFeedbackServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("customername");
        String email = request.getParameter("email");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String comments = request.getParameter("comments");

        Feedback fb = new Feedback();

        fb.setFeedbackid(id);
        fb.setCustomername(name);
        fb.setEmail(email);
        fb.setRating(rating);
        fb.setComments(comments);

        FeedbackDAO dao = new FeedbackDAOImpl();

        dao.updateFeedback(fb);

        response.sendRedirect("view/view_feedbacks.jsp");
    }
}