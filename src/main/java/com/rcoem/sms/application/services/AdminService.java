package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.AdminDetails;
import com.rcoem.sms.domain.entities.Admin;
import java.util.List;

public interface AdminService {
    Admin saveAdmin(Admin admin);
    Admin getAdminById(Long id);
    List<Admin> getAllAdmins();
    Admin updateAdmin(Long id, Admin admin);
    void deleteAdmin(Long id);

    AdminDetails createAdmin(AdminDetails adminDetails);

    AdminDetails updateAdminById(AdminDetails adminDetails);

    void deleteAdminById(AdminDetails admin);

    void deleteAdminById(Long id);
}
