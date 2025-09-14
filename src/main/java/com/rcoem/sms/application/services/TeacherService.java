package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.TeacherDetails;
import com.rcoem.sms.domain.entities.Teacher;
import java.util.List;

public interface TeacherService {
    TeacherDetails createTeacher(TeacherDetails teacherDetails);

    Teacher saveTeacher(Teacher teacher);
    TeacherDetails getTeacherById(Long id);
    List<TeacherDetails> getAllTeachers();
    Teacher updateTeacher(Long id, Teacher teacher);
    void deleteTeacher(Long id);

    TeacherDetails updateTeacherById(TeacherDetails teacherDetails);

    void deleteTeacherById(TeacherDetails teacherDetails);
}
