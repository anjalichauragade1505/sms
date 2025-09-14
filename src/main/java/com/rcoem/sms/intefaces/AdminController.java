package com.rcoem.sms.intefaces;

import com.rcoem.sms.application.dto.AdminDetails;
import com.rcoem.sms.application.services.AdminService;
import com.rcoem.sms.domain.entities.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping
    public ResponseEntity<List<Admin>> getAllAdmins() {
        return ResponseEntity.ok(adminService.getAllAdmins());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminDetails> getAdminById(@PathVariable String id) {
        Admin admin = adminService.getAdminById(Long.valueOf(id));
        return (admin != null) ? (ResponseEntity<AdminDetails>) ResponseEntity.ok() : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<AdminDetails> createAdmin(@RequestBody AdminDetails adminDetails) {
        AdminDetails created = adminService.createAdmin(adminDetails);
        return ResponseEntity.created(URI.create("/admins/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDetails> updateAdmin(@PathVariable String id, @RequestBody AdminDetails adminDetails) {
        adminDetails.setId(Long.valueOf(id));
        AdminDetails updated = adminService.updateAdminById(adminDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable String id) {
        Admin admin = adminService.getAdminById(Long.valueOf(id));
        if (admin == null) return ResponseEntity.notFound().build();
        adminService.deleteAdminById(admin.getId());
        return ResponseEntity.noContent().build();
    }

}
