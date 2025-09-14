package com.rcoem.sms.domain.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "admins")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private String password;

    public Admin(String id, String username, String email, String password) {
    }

    public void setFname(Object fname) {
    }

    public void setLname(Object lname) {
    }

    public void setStatus(Object status) {
    }

    public void setCreated(Object created) {
    }

    public Object getFname() {
        return null;
    }

    public Object getLname() {
        return null;
    }

    public Object getStatus() {
        return null;
    }

    public Object getCreated() {
        return null;
    }
}
