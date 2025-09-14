package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.TeacherDetails;
import com.rcoem.sms.application.mapper.TeacherMapper;
import com.rcoem.sms.domain.entities.Teacher;
import com.rcoem.sms.domain.repositories.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private TeacherMapper teacherMapper;

    @Override
    public TeacherDetails createTeacher(TeacherDetails teacherDetails) {
        Teacher saved = teacherRepository.save(teacherMapper.toEntity(teacherDetails));
        return teacherMapper.toDto(saved);
    }

    @Override
    public Teacher saveTeacher(Teacher teacher) {
        return null;
    }

    @Override
    public TeacherDetails getTeacherById(Long id) {
        Optional<Teacher> teacher = teacherRepository.findById(id);
        return teacher.map(teacherMapper::toDto).orElse(null);
    }

    @Override
    public List<TeacherDetails> getAllTeachers() {
        return teacherRepository.findAll()
                .stream()
                .map(teacherMapper::toDto)
                .toList();
    }

    @Override
    public Teacher updateTeacher(Long id, Teacher teacher) {
        return null;
    }

    @Override
    public void deleteTeacher(Long id) {

    }

    @Override
    public TeacherDetails updateTeacherById(TeacherDetails teacherDetails) {
        Teacher updated = teacherRepository.save(teacherMapper.toEntity(teacherDetails));
        return teacherMapper.toDto(updated);
    }

    @Override
    public void deleteTeacherById(TeacherDetails teacherDetails) {
        teacherRepository.delete(teacherMapper.toEntity(teacherDetails));
    }
}

