package com.university.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "registrations")
@XmlAccessorType(XmlAccessType.FIELD)
public class RegistrationList {
    @XmlElement(name = "registration")
    private List<ExamRegistration> list = new ArrayList<>();

    public RegistrationList() {}

    public RegistrationList(List<ExamRegistration> list) {
        this.list = list;
    }

    public List<ExamRegistration> getList() { return list; }
}