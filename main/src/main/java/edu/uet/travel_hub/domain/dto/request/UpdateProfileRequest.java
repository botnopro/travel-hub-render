package edu.uet.travel_hub.domain.dto.request;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String name;
    private String username;
    private String bio;
    private String email;
    private String phoneNumber;
}
