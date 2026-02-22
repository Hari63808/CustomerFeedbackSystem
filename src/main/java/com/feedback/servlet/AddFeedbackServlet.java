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

@WebServlet("/AddFeedbackServlet")
public class AddFeedbackServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = -5387887333128385705L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("customername");
        String email = request.getParameter("email");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String comments = request.getParameter("comments");

        Feedback fb = new Feedback();

        fb.setCustomername(name);
        fb.setEmail(email);
        fb.setRating(rating);
        fb.setComments(comments);

        FeedbackDAO dao = new FeedbackDAOImpl();

        dao.addFeedback(fb);

        response.sendRedirect("view/view_feedbacks.jsp");
    }
}