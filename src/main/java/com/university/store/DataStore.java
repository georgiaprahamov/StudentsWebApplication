package com.university.store;

import com.university.model.ExamRegistration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DataStore {
    // Тук пазим всички записи
    private static final List<ExamRegistration> records = new ArrayList<>();

    // Добавяне на нов запис с проверка
    public static synchronized boolean add(ExamRegistration newReg) {
        for (ExamRegistration reg : records) {
            // Проверяваме дали същият студент вече има запис за същата дисциплина и същия етап
            if (reg.getStudentId().equals(newReg.getStudentId()) &&
                    reg.getSubject().equals(newReg.getSubject()) &&
                    reg.getStage().equals(newReg.getStage())) {
                return false; // Записът се отказва, вече съществува
            }
        }
        records.add(newReg);
        return true;
    }

    // Вземане на всички записи, подредени по дисциплина по азбучен ред
    public static synchronized List<ExamRegistration> getAllSorted() {
        List<ExamRegistration> copy = new ArrayList<>(records);
        copy.sort(Comparator.comparing(ExamRegistration::getSubject));
        return copy;
    }

    // Търсене по входящ номер
    public static synchronized List<ExamRegistration> getById(String id) {
        List<ExamRegistration> result = new ArrayList<>();
        for (ExamRegistration reg : records) {
            if (reg.getStudentId().equals(id)) {
                result.add(reg);
            }
        }
        return result;
    }
}