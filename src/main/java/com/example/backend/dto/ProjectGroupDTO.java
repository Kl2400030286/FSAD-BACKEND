package com.example.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class ProjectGroupDTO {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    private String name;
    private String description;
    private Long subjectId;
    private Integer maxMembers;

    public ProjectGroupDTO() {}

    public ProjectGroupDTO(Long id, String name, String description, Long subjectId, Integer maxMembers) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.subjectId = subjectId;
        this.maxMembers = maxMembers;
    }

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getMaxMembers() {
        return maxMembers;
    }

    public void setMaxMembers(Integer maxMembers) {
        this.maxMembers = maxMembers;
    }
}