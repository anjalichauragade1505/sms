package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.domain.entities.Course;
import java.util.List;

public interface CourseService {
    Course saveCourse(Course course);
    CourseDetails getCourseById(Long id);
    List<CourseDetails> getAllCourses();
    Course updateCourse(Long id, Course course);

    CourseDetails updateCourse(Long id, CourseDetails courseDetails);

    void deleteCourse(Long id);

    void deleteCourseById(CourseDetails course);

    CourseDetails createCourse(CourseDetails courseDetails);

    CourseDetails updateCourseById(CourseDetails courseDetails);
}
