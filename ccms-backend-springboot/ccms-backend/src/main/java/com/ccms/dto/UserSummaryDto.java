package com.ccms.dto;

import com.ccms.model.User;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record UserSummaryDto(
        @JsonProperty("_id") String id,
        String name,
        String email,
        String role,
        String department
) {
    public static UserSummaryDto from(User user) {
        return UserSummaryDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .department(user.getDepartment())
                .build();
    }
}
