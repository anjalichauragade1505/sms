package com.rcoem.sms.intefaces;

import com.rcoem.sms.application.dto.TeacherDetails;
import com.rcoem.sms.application.services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeachersController {

    @Autowired
    private TeacherService teacherService;

    // CREATE
    @PostMapping
    public ResponseEntity<TeacherDetails> addTeacher(@RequestBody TeacherDetails teacherDetails) {
        TeacherDetails insertedTeacher = teacherService.createTeacher(teacherDetails);
        return ResponseEntity.created(URI.create("/teachers/" + insertedTeacher.getId()))
                .body(insertedTeacher);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<TeacherDetails>> getTeachers() {
        return ResponseEntity.ok(teacherService.getAllTeachers());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TeacherDetails> getTeacherById(@PathVariable String id) {
        TeacherDetails teacherDetails = teacherService.getTeacherById(Long.valueOf(id));
        if (teacherDetails == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(teacherDetails);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<TeacherDetails> updateTeacher(@PathVariable String id, @RequestBody TeacherDetails teacherDetails) {
        teacherDetails.setId(String.valueOf(Long.valueOf(id)));
        TeacherDetails updatedTeacher = teacherService.updateTeacherById(teacherDetails);
        return ResponseEntity.ok(updatedTeacher);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable String id) {
        TeacherDetails existingTeacher = teacherService.getTeacherById(Long.valueOf(id));
        if (existingTeacher == null) {
            return ResponseEntity.notFound().build();
        }
        teacherService.deleteTeacherById(existingTeacher);
        return ResponseEntity.noContent().build();
    }
}
