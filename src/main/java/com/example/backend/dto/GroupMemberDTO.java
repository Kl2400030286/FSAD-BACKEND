package com.example.backend.dto;

import java.time.LocalDateTime;

public class GroupMemberDTO {
    private Long id;
    private Long groupId;
    private Long userId;
    private String userName;
    private String userEmail;
    private LocalDateTime joinedAt;

    public GroupMemberDTO() {}

    public GroupMemberDTO(Long id, Long groupId, Long userId, String userName, String userEmail, LocalDateTime joinedAt) {
        this.id = id;
        this.groupId = groupId;
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.joinedAt = joinedAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getGroupId() { return groupId; }
    public void setGroupId(Long groupId) { this.groupId = groupId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
}
