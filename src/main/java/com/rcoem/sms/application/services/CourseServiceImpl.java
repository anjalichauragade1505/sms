package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.domain.entities.Course;
import com.rcoem.sms.domain.repositories.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseDetails createCourse(CourseDetails courseDetails) {
        Course course = new Course();
        course.setName(courseDetails.getCourseName());
        course.setDescription(courseDetails.getDescription());
        Course saved = courseRepository.save(course);
        return new CourseDetails(saved.getId(), saved.getName(), saved.getDescription());
    }

    @Override
    public CourseDetails updateCourseById(CourseDetails courseDetails) {
        return null;
    }

    @Override
    public List<CourseDetails> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(course -> new CourseDetails(course.getId(), course.getName(), course.getDescription()))
                .collect(Collectors.toList()).reversed();
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        return null;
    }

    @Override
    public Course saveCourse(Course course) {
        return null;
    }

    @Override
    public CourseDetails getCourseById(Long id) {
        return courseRepository.findById(id)
                .map(course -> new CourseDetails(course.getId(), course.getName(), course.getDescription()))
                .orElse(null);
    }

    @Override
    public CourseDetails updateCourse(Long id, CourseDetails courseDetails) {
        return courseRepository.findById(id).map(existing -> {
            existing.setName(courseDetails.getCourseName());
            existing.setDescription(courseDetails.getDescription());
            Course updated = courseRepository.save(existing);
            return new CourseDetails(updated.getId(), updated.getName(), updated.getDescription());
        }).orElse(null);
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    @Override
    public void deleteCourseById(CourseDetails course) {

    }
}
