package com.rcoem.sms.application.dto;

import lombok.*;

@Data
@NoArgsConstructor

public class AdminDetails {
    private Long id;
    private String username;
    private String email;
    private String password;


    public AdminDetails(Long id, String username, String password, String email) {
    }
}
