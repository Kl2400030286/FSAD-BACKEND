package com.example.backend.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "project_groups")
public class ProjectGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private Integer maxMembers = 5;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public ProjectGroup() {}

    public Long getId() { return id; }
    public Subject getSubject() { return subject; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Integer getMaxMembers() { return maxMembers; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setSubject(Subject subject) { this.subject = subject; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setMaxMembers(Integer maxMembers) { this.maxMembers = maxMembers; }
}