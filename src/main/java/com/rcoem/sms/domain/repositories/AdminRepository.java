package com.rcoem.sms.domain.repositories;

import com.rcoem.sms.domain.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
