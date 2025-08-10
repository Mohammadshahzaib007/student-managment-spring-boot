package com.codingshuttle.youtube.learningSpringBoot.service.impl;

import com.codingshuttle.youtube.learningSpringBoot.dto.AddStudentRequestDto;
import com.codingshuttle.youtube.learningSpringBoot.dto.StudentDto;
import com.codingshuttle.youtube.learningSpringBoot.entity.Student;
import com.codingshuttle.youtube.learningSpringBoot.repository.StudentRepository;
import com.codingshuttle.youtube.learningSpringBoot.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final ModelMapper modelMapper;

//    public StudentServiceImpl(StudentRepository repository) {
//        this.repository = repository;
//    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = repository.findAll();
        return students
                .stream()
                .map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail()))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addNewStudent) {
        Student newStudent = modelMapper.map(addNewStudent, Student.class);
        Student student = repository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Student does not exists by id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudent) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        modelMapper.map(addStudent, student);

        student = repository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> update) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + id));
        update.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });

        Student saveStudent = repository.save(student);
        return modelMapper.map(saveStudent, StudentDto.class);
    }
}
