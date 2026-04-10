package com.example.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Submission Data Transfer Object")
public class SubmissionDTO {
    
    @Schema(description = "Unique identifier of the submission", example = "1")
    private Long id;
    
    @Schema(description = "ID of the subject", example = "1")
    private Long subjectId;
    
    @Schema(description = "ID of the group", example = "1")
    private Long groupId;
    
    @Schema(description = "Title of the submission", example = "Midterm Project")
    private String title;
    
    @Schema(description = "Description of the submission", example = "Detailed report on project progress")
    private String description;
    
    @Schema(description = "URL of the submitted work", example = "https://github.com/example/project")
    private String submissionUrl;
    
    @Schema(description = "Timestamp when the submission was made")
    private LocalDateTime submittedAt;
    
    @Schema(description = "Feedback from the teacher", example = "Good progress, focus on UI")
    private String feedback;
    
    @Schema(description = "Score given to the submission", example = "85.0")
    private Double score;

    @Schema(description = "ID of the user who submitted", example = "1")
    private Long userId;

    @Schema(description = "Name of the user who submitted", example = "John Doe")
    private String userName;

    @Schema(description = "ID of the assignment", example = "1")
    private Long assignmentId;

    public SubmissionDTO() {}

    public SubmissionDTO(Long id, Long subjectId, Long groupId, String title, String description, String submissionUrl, LocalDateTime submittedAt, String feedback, Double score, Long userId, String userName, Long assignmentId) {
        this.id = id;
        this.subjectId = subjectId;
        this.groupId = groupId;
        this.title = title;
        this.description = description;
        this.submissionUrl = submissionUrl;
        this.submittedAt = submittedAt;
        this.feedback = feedback;
        this.score = score;
        this.userId = userId;
        this.userName = userName;
        this.assignmentId = assignmentId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
    public Long getGroupId() { return groupId; }
    public void setGroupId(Long groupId) { this.groupId = groupId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSubmissionUrl() { return submissionUrl; }
    public void setSubmissionUrl(String submissionUrl) { this.submissionUrl = submissionUrl; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public Long getAssignmentId() { return assignmentId; }
    public void setAssignmentId(Long assignmentId) { this.assignmentId = assignmentId; }
}
