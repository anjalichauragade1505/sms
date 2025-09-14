package com.rcoem.sms.application.mapper;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.domain.entities.Course;

public class CourseMapper {

    public static CourseDetails toDto(Course course) {
        if (course == null) return null;
        return new CourseDetails(
                course.getId(),          // Long id
                course.getName(),        // mapped to courseName in DTO
                course.getDescription()
        );
    }

    public static Course toEntity(CourseDetails dto) {
        if (dto == null) return null;
        Course course = new Course();
        course.setId(dto.getId());
        course.setName(dto.getCourseName());    // match DTO field
        course.setDescription(dto.getDescription());
        return course;
    }

}
