package com.rcoem.sms.application.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherDetails {
    private String id;
    private String name;
    private String subject;
    private String email;

    public TeacherDetails(Long id, String name, String subject, String email) {
    }

    public Object getFname() {
        return null;
    }

    public String getLname() {
        return "";
    }

    public String getStatus() {
        return "";
    }

    public void setLname(Object lname) {
    }

    public void setStatus(Object status) {
    }
}
