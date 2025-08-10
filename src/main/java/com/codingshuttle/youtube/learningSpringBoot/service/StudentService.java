package com.codingshuttle.youtube.learningSpringBoot.service;

import com.codingshuttle.youtube.learningSpringBoot.dto.AddStudentRequestDto;
import com.codingshuttle.youtube.learningSpringBoot.dto.StudentDto;

import java.net.URI;
import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addNewStudent);

    void deleteStudent(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudent);

    StudentDto updatePartialStudent(Long id, Map<String, Object> update);
}
