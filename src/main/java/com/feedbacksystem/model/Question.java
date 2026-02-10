package com.feedbacksystem.model;

public class Question {
    private int questionId;
    private String questionText;
    private String targetRole;

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getTargetRole() {
        return targetRole;
    }

    public void setTargetRole(String targetRole) {
        this.targetRole = targetRole;
    }

    private String appliesToFeedbackType;

    public String getAppliesToFeedbackType() {
        return appliesToFeedbackType;
    }

    public void setAppliesToFeedbackType(String appliesToFeedbackType) {
        this.appliesToFeedbackType = appliesToFeedbackType;
    }
}
