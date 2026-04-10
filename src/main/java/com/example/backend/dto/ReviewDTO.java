package com.example.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Review Data Transfer Object")
public class ReviewDTO {
    
    @Schema(description = "Unique identifier of the review", example = "1")
    private Long id;
    
    @Schema(description = "ID of the submission being reviewed", example = "1")
    private Long submissionId;
    
    @Schema(description = "ID of the reviewer user", example = "1")
    private Long reviewerId;
    
    @Schema(description = "Review comments or feedback", example = "The implementation is clean but lacks unit tests.")
    private String comments;
    
    @Schema(description = "Rating given to the project (1-5)", example = "4")
    private Integer rating;
    
    @Schema(description = "Timestamp when the review was submitted")
    private LocalDateTime reviewedAt;

    public ReviewDTO() {}

    public ReviewDTO(Long id, Long submissionId, Long reviewerId, String comments, Integer rating, LocalDateTime reviewedAt) {
        this.id = id;
        this.submissionId = submissionId;
        this.reviewerId = reviewerId;
        this.comments = comments;
        this.rating = rating;
        this.reviewedAt = reviewedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSubmissionId() { return submissionId; }
    public void setSubmissionId(Long submissionId) { this.submissionId = submissionId; }
    public Long getReviewerId() { return reviewerId; }
    public void setReviewerId(Long reviewerId) { this.reviewerId = reviewerId; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }
}
