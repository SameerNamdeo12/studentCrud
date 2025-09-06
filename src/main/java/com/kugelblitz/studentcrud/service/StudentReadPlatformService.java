package com.kugelblitz.studentcrud.service;

import com.kugelblitz.studentcrud.data.StudentData;
import com.kugelblitz.studentcrud.domain.Student;

import java.util.List;

public interface StudentReadPlatformService {

    List<Student> getAllStudents();
    Student  findStudentById(Long id);

}
