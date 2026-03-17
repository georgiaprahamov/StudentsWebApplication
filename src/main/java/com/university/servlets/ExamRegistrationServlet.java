package com.university.servlets;

import com.university.model.ExamRegistration;
import com.university.store.DataStore;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBContext;
import java.io.IOException;

@WebServlet("/exams")
public class ExamRegistrationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            // Четем XML от заявката и го превръщаме в обект ExamRegistration
            JAXBContext context = JAXBContext.newInstance(ExamRegistration.class);
            ExamRegistration newReg = (ExamRegistration) context.createUnmarshaller().unmarshal(req.getInputStream());

            // Опитваме се да го запазим
            boolean isAdded = DataStore.add(newReg);

            resp.setContentType("application/xml");
            if (isAdded) {
                resp.setStatus(200);
                resp.getWriter().write("<message>Успешно записване</message>");
            } else {
                resp.setStatus(400); // Грешка, ако вече е записан
                resp.getWriter().write("<message>Студентът вече е записан за този изпит на този етап!</message>");
            }
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("<message>Грешка при обработката на данните</message>");
        }
    }
}