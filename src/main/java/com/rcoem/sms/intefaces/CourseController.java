package com.rcoem.sms.intefaces;

import com.rcoem.sms.application.dto.CourseDetails;

import com.rcoem.sms.application.services.CourseService;
import com.rcoem.sms.domain.entities.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<List<CourseDetails>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDetails> getCourseById(@PathVariable String id) {
        CourseDetails course = courseService.getCourseById(Long.valueOf(id));
        return (course != null) ? (ResponseEntity<CourseDetails>) ResponseEntity.ok() : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<CourseDetails> createCourse(@RequestBody CourseDetails courseDetails) {
        CourseDetails created = courseService.createCourse(courseDetails);
        return ResponseEntity.created(URI.create("/courses/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDetails> updateCourse(@PathVariable String id, @RequestBody CourseDetails courseDetails) {
        courseDetails.setId(Long.valueOf(String.valueOf(Long.valueOf(id))));
        CourseDetails updated = courseService.updateCourseById(courseDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String id) {
        CourseDetails course = courseService.getCourseById(Long.valueOf(id));
        if (course == null) return ResponseEntity.notFound().build();
        courseService.deleteCourseById(course);
        return ResponseEntity.noContent().build();
    }
}
