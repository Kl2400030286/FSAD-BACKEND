package com.example.backend.payload.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request to verify user email using a code")
public class VerifyRequest {
    
    @Schema(description = "User email address", example = "user@example.com")
    private String email;
    
    @Schema(description = "6-digit verification code", example = "123456")
    private String code;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
