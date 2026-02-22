package com.feedback.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.feedback.model.Feedback;
import com.feedback.util.DBConnection;

public class FeedbackDAOImpl implements FeedbackDAO {

    // ADD FEEDBACK
    @Override
    public void addFeedback(Feedback fb) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO feedback (customername, email, rating, comments) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, fb.getCustomername());
            ps.setString(2, fb.getEmail());
            ps.setInt(3, fb.getRating());
            ps.setString(4, fb.getComments());

            ps.executeUpdate();

            System.out.println("Feedback added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW ALL FEEDBACKS
    @Override
    public List<Feedback> getAllFeedbacks() {

        List<Feedback> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM feedback";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Feedback fb = new Feedback();

                fb.setFeedbackid(rs.getInt("feedbackid"));
                fb.setCustomername(rs.getString("customername"));
                fb.setEmail(rs.getString("email"));
                fb.setRating(rs.getInt("rating"));
                fb.setComments(rs.getString("comments"));

                list.add(fb);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // DELETE FEEDBACK
    @Override
    public void deleteFeedback(int feedbackid) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM feedback WHERE feedbackid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, feedbackid);

            ps.executeUpdate();

            System.out.println("Feedback deleted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET FEEDBACK BY ID
    @Override
    public Feedback getFeedbackById(int feedbackid) {

        Feedback fb = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM feedback WHERE feedbackid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, feedbackid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                fb = new Feedback();

                fb.setFeedbackid(rs.getInt("feedbackid"));
                fb.setCustomername(rs.getString("customername"));
                fb.setEmail(rs.getString("email"));
                fb.setRating(rs.getInt("rating"));
                fb.setComments(rs.getString("comments"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return fb;
    }

    // UPDATE FEEDBACK
    @Override
    public void updateFeedback(Feedback fb) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE feedback SET customername=?, email=?, rating=?, comments=? WHERE feedbackid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, fb.getCustomername());
            ps.setString(2, fb.getEmail());
            ps.setInt(3, fb.getRating());
            ps.setString(4, fb.getComments());
            ps.setInt(5, fb.getFeedbackid());

            ps.executeUpdate();

            System.out.println("Feedback updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}