package com.kugelblitz.studentcrud.service;

import com.kugelblitz.studentcrud.domain.Student;
import com.kugelblitz.studentcrud.domain.StudentRepository;
import com.kugelblitz.studentcrud.exception.IdNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;

@Component
public class StudentWritePlatformServiceImpl implements StudentWritePlatformService{

    private final StudentRepository studentRepository ;

    @Autowired
    public StudentWritePlatformServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    @Override
    public Student CreateStudent(Student student) {


        Student newStudent = new Student();
       newStudent.setStudentName(student.getStudentName());
       newStudent.setMobileNumber(student.getMobileNumber());
       newStudent.setMail(student.getMail());
       newStudent.setSyllabus(student.getSyllabus());
        studentRepository.save(newStudent);
        return newStudent;
    }

    @Override
    public Optional<Student> UpdateStudent(Long id, Student student) {
       Optional<Student> optionalStudents=studentRepository.findById(id);
       if(optionalStudents.isPresent()){
           Student updateStudent=optionalStudents.get();
           updateStudent.setStudentName(student.getStudentName());
           updateStudent.setSyllabus(student.getSyllabus());
           updateStudent.setMail(student.getMail());
           updateStudent.setMobileNumber(student.getMobileNumber());
                   Student newStudent  = studentRepository.save(updateStudent);
           return Optional.of(newStudent);
       }else{
           throw new IdNotFoundException("id not found : "+id);
       }
    }

    @Override
    public Map<String, String> DeleteStudent(Long studentId) {
        if(studentRepository.existsById(studentId)){
            studentRepository.deleteById(studentId);
            return Map.of("message", "Student deleted successfully");
        }else {
            throw new IdNotFoundException("id not present : "+studentId);
        }
    }
}
