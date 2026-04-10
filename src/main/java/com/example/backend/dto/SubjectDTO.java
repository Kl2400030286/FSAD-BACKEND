package com.example.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Subject Data Transfer Object")
public class SubjectDTO {
    
    @Schema(description = "Unique identifier of the subject", example = "1")
    private Long id;
    
    @Schema(description = "Name of the subject", example = "Mathematics")
    private String name;
    
    @Schema(description = "Code of the subject", example = "MATH101")
    private String code;
    
    @Schema(description = "Description of the subject", example = "Foundations of calculus")
    private String description;

    public SubjectDTO() {}

    public SubjectDTO(Long id, String name, String code, String description) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
