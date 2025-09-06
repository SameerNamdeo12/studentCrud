package com.kugelblitz.studentcrud.service;

import com.kugelblitz.studentcrud.data.StudentData;
import com.kugelblitz.studentcrud.domain.Student;
import com.kugelblitz.studentcrud.domain.StudentRepository;
import com.kugelblitz.studentcrud.exception.IdNotFoundException;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class StudentReadPlatformServiceImpl implements StudentReadPlatformService{

    private final StudentRepository studentRepository;

    public StudentReadPlatformServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IdNotFoundException("Student with this id is not found: " + id));
    }

}
