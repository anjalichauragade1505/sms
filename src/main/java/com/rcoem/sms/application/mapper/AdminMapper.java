package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.AdminDetails;
import com.rcoem.sms.domain.entities.Admin;

public class AdminMapper {


        public static AdminDetails toDto(Admin admin) {
            if (admin == null) return null;
            // Exclude password from DTO for security
            return new AdminDetails(admin.getId(), admin.getUsername(), admin.getEmail(), null);
        }

        public static Admin toEntity(AdminDetails dto) {
            if (dto == null) return null;
            return new Admin(dto.getId(), dto.getUsername(), dto.getEmail(), dto.getPassword());
        }


}
