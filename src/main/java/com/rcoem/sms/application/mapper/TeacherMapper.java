package com.rcoem.sms.application.mapper;
import lombok.*;
import com.rcoem.sms.domain.entities.Teacher;
import org.springframework.stereotype.Component;
import com.rcoem.sms.application.dto.TeacherDetails;


@Component
public class TeacherMapper {

    public TeacherDetails toDto(Teacher teacher) {
        if (teacher == null) return null;
        TeacherDetails dto = new TeacherDetails();
        dto.setId(String.valueOf(teacher.getId()));
        dto.setName(teacher.getFname());
        dto.setLname(teacher.getLname());
        dto.setEmail(teacher.getEmail());
        dto.setSubject(teacher.getSubject());
        dto.setStatus(teacher.getStatus());
        return dto;
    }

    public Teacher toEntity(TeacherDetails dto) {
        if (dto == null) return null;
        Teacher teacher = new Teacher();
        teacher.setId(Long.valueOf(dto.getId()));
        teacher.setFname(dto.getFname());
        teacher.setName(dto.getLname());
        teacher.setEmail(dto.getEmail());
        teacher.setSubject(dto.getSubject());
        teacher.setName(dto.getStatus());
        return teacher;
    }

}

