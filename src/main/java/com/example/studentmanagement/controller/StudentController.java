package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

 private final StudentService service;

 public StudentController(StudentService service) {
  this.service = service;
 }

 @Operation(summary = "Add a new student")
 @PostMapping
 public ResponseEntity<Student> addStudent(@RequestBody Student student) {
  return ResponseEntity.ok(service.saveStudent(student));
 }

 @Operation(summary = "Retrieve all students")
 @GetMapping
 public List<Student> getAllStudents() {
  return service.getAllStudents();
 }

 @Operation(summary = "Retrieve a student by ID")
 @GetMapping("/{id}")
 public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
  return service.getStudentById(id)
    .map(ResponseEntity::ok)
    .orElse(ResponseEntity.notFound().build());
 }

 @Operation(summary = "Update a student")
 @PutMapping("/{id}")
 public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
  return service.updateStudent(id, student)
    .map(ResponseEntity::ok)
    .orElse(ResponseEntity.notFound().build());
 }

 @Operation(summary = "Delete a student")
 @DeleteMapping("/{id}")
 public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
  if(service.deleteStudent(id)) {
   return ResponseEntity.noContent().build();
  }
  return ResponseEntity.notFound().build();
 }
}
