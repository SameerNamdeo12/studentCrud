package com.kugelblitz.studentcrud.service;

import com.kugelblitz.studentcrud.domain.Student;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;
import java.util.Optional;

public interface StudentWritePlatformService {

    Student CreateStudent( Student student );
   Optional<Student> UpdateStudent(Long id , Student student);
    Map<String, String> DeleteStudent(Long studentId);
}
