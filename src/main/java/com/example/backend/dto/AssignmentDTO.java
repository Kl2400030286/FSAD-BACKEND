package com.example.backend.dto;

import java.time.LocalDateTime;

public class AssignmentDTO {
    private Long id;
    private Long subjectId;
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private String questionsFile;
    private String questionsFileUrl;
    private LocalDateTime createdAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }
    public String getQuestionsFile() { return questionsFile; }
    public void setQuestionsFile(String questionsFile) { this.questionsFile = questionsFile; }
    public String getQuestionsFileUrl() { return questionsFileUrl; }
    public void setQuestionsFileUrl(String questionsFileUrl) { this.questionsFileUrl = questionsFileUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
