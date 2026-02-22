package com.feedback.model;

public class Feedback {

    private int feedbackid;
    private String customername;
    private String email;
    private int rating;
    private String comments;

    public Feedback() {
    }

    public Feedback(int feedbackid, String customername, String email, int rating, String comments) {
        this.feedbackid = feedbackid;
        this.customername = customername;
        this.email = email;
        this.rating = rating;
        this.comments = comments;
    }

    public int getFeedbackid() {
        return feedbackid;
    }

    public void setFeedbackid(int feedbackid) {
        this.feedbackid = feedbackid;
    }

    public String getCustomername() {
        return customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}