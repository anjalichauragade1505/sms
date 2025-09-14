package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.AdminDetails;
import com.rcoem.sms.domain.entities.Admin;
import com.rcoem.sms.domain.repositories.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;

    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    @Override
    public Admin getAdminById(Long id) {
        return adminRepository.findById(id).orElse(null);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public Admin updateAdmin(Long id, Admin admin) {
        return adminRepository.findById(id)
                .map(existing -> {
                    existing.setUsername(admin.getUsername());
                    existing.setEmail(admin.getEmail());
                    existing.setPassword(admin.getPassword());
                    return adminRepository.save(existing);
                })
                .orElse(null);
    }

    @Override
    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }

    @Override

    public AdminDetails createAdmin(AdminDetails adminDetails) {
        if (adminDetails == null) {
            return null;
        }

        // Convert DTO to Entity
        Admin admin = new Admin();
        admin.setId(Long.valueOf(adminDetails.getId()));
        admin.setUsername(adminDetails.getUsername());
        admin.setPassword(adminDetails.getPassword());
        admin.setEmail(adminDetails.getEmail());

        // Save entity
        Admin savedAdmin = adminRepository.save(admin);

        // Convert back to DTO
        return new AdminDetails(
                savedAdmin.getId(),
                savedAdmin.getUsername(),
                savedAdmin.getPassword(),
                savedAdmin.getEmail()
        );
    }


    @Override
    public AdminDetails updateAdminById(AdminDetails adminDetails) {
        return null;
    }

    @Override
    public void deleteAdminById(AdminDetails admin) {

    }

    @Override
    public void deleteAdminById(Long id) {

    }
}
