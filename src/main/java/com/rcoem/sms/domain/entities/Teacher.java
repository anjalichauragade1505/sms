package com.rcoem.sms.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.*;
@Entity
@Table(name = "teachers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String subject;
    private String email;

    public Teacher(String id, String name, String subject, String email) {
    }

    public String getFname() {
        return "";
    }

    public void setFname(Object fname) {
    }

    public Object getLname() {
        return null;
    }

    public Object getStatus() {
        return null;
    }
}
