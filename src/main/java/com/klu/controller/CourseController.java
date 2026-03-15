package com.klu.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Course;
import com.klu.service.CourseServic;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseServic service;

    // ADD COURSE
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {

        if(course.getTitle()==null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid course data");
        }

        service.addCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Course Added Successfully");
    }

    // GET ALL COURSES
    @GetMapping
    public ResponseEntity<List<Course>> getCourses(){

        return ResponseEntity.ok(service.getAllCourses());
    }

    // GET COURSE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable int id){

        Course c = service.getCourseById(id);

        if(c==null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity.ok(c);
    }

    // UPDATE COURSE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id,
                                          @RequestBody Course course){

        Course updated = service.updateCourse(id, course);

        if(updated==null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity.ok("Course Updated Successfully");
    }

    // DELETE COURSE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id){

        boolean deleted = service.deleteCourse(id);

        if(!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity.ok("Course Deleted Successfully");
    }

    // SEARCH COURSE BY TITLE
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchCourse(@PathVariable String title){

        List<Course> list = service.searchByTitle(title);

        if(list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No Courses Found");
        }

        return ResponseEntity.ok(list);
    }
}