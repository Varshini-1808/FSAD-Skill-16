package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

 private final StudentRepository repository;

 public StudentService(StudentRepository repository) {
  this.repository = repository;
 }

 public Student saveStudent(Student s) {
  return repository.save(s);
 }

 public List<Student> getAllStudents() {
  return repository.findAll();
 }

 public Optional<Student> getStudentById(Long id) {
  return repository.findById(id);
 }

 public Optional<Student> updateStudent(Long id, Student student) {
  return repository.findById(id).map(existing -> {
   existing.setName(student.getName());
   existing.setEmail(student.getEmail());
   existing.setCourse(student.getCourse());
   return repository.save(existing);
  });
 }

 public boolean deleteStudent(Long id) {
  if(repository.existsById(id)) {
   repository.deleteById(id);
   return true;
  }
  return false;
 }
}
