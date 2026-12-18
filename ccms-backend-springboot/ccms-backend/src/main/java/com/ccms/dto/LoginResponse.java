package com.ccms.dto;

import lombok.Builder;

@Builder
public record LoginResponse(String token, UserInfo user) {
    @Builder
    public record UserInfo(String id, String name, String email, String role) {
    }
}
