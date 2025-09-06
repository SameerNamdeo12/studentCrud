package com.kugelblitz.studentcrud.api;

import com.kugelblitz.studentcrud.domain.Student;
import com.kugelblitz.studentcrud.service.StudentReadPlatformService;
import com.kugelblitz.studentcrud.service.StudentWritePlatformService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/student/v1/")
public class StudentApiResource {

     private final StudentReadPlatformService studentReadPlatformService ;
     private final StudentWritePlatformService studentWritePlatformService ;

@Autowired
    public StudentApiResource(StudentReadPlatformService studentReadPlatformService,
                              StudentWritePlatformService studentWritePlatformService) {
        this.studentReadPlatformService = studentReadPlatformService;
        this.studentWritePlatformService = studentWritePlatformService;
    }


    @PostMapping("/saveStudent")
    public Student saveStudent(@RequestBody Student student){
   return studentWritePlatformService.CreateStudent(student);
    }

    @GetMapping("/getStudent")
    public List<Student> fatchStudents(){
    return studentReadPlatformService.getAllStudents();
    }

    @GetMapping("/getById/{id}")
    public Student fetchByStudentId(@PathVariable long id){
    return studentReadPlatformService.findStudentById(id);
    }

    @PutMapping("/updateStudent/{id}")
    public Optional<Student> studentUpdate(@PathVariable long id, @RequestBody Student student){
    return studentWritePlatformService.UpdateStudent(id,student);
    }

    @DeleteMapping("/deleteStudent/{id}")
    public Map<String, String> studentDeleteById(@PathVariable long id){
     return studentWritePlatformService.DeleteStudent(id);
    }
}
