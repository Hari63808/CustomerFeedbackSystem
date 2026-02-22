package com.feedback.dao;

import java.util.List;
import com.feedback.model.Feedback;

public interface FeedbackDAO {

    void addFeedback(Feedback fb);

    List<Feedback> getAllFeedbacks();

    void deleteFeedback(int feedbackid);

    Feedback getFeedbackById(int feedbackid);

    void updateFeedback(Feedback fb);

}