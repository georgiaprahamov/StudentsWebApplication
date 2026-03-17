package com.university.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "registration")
@XmlAccessorType(XmlAccessType.FIELD)
public class ExamRegistration {
    private String studentId;
    private String fullName;
    private String major;
    private String stage;
    private String subject;

    // Празен конструктор, нужен за XML преобразуването
    public ExamRegistration() {}

    // Гетъри и сетъри, за да четем и записваме данните
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
}