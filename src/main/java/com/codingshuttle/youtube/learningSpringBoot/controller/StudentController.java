package com.codingshuttle.youtube.learningSpringBoot.controller;

import com.codingshuttle.youtube.learningSpringBoot.dto.AddStudentRequestDto;
import com.codingshuttle.youtube.learningSpringBoot.dto.StudentDto;
import com.codingshuttle.youtube.learningSpringBoot.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

//    public StudentController(StudentRepository repository) {
//        this.repository = repository;
//    }


    @GetMapping
    public ResponseEntity<List<StudentDto>> getStudents() {
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addNewStudent) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addNewStudent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudent) {
        return ResponseEntity.ok(studentService.updateStudent(id,addStudent));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String, Object> update) {
        return ResponseEntity.ok(studentService.updatePartialStudent(id,update));
    }
}
