package com.kugelblitz.studentcrud.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "m_student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(name="studentName")
     private String studentName ;
    @Column(name="syllabus")
     private String syllabus ;
    @Column(name="mail")
     private String mail;
    @Column(name = "mobileNumber")
     private String mobileNumber ;


    public Student(Long id, String studentName, String syllabus, String mail, String mobileNumber) {
        this.id = id;
        this.studentName = studentName;
        this.syllabus = syllabus;
        this.mail = mail;
        this.mobileNumber = mobileNumber;
    }

    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSyllabus() {
        return syllabus;
    }

    public void setSyllabus(String syllabus) {
        this.syllabus = syllabus;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
