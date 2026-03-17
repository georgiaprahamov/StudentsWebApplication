package com.university.servlets;

import com.university.model.RegistrationList;
import com.university.store.DataStore;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBContext;
import java.io.IOException;

@WebServlet("/exams/view")
public class ViewExamServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/xml");
        resp.setCharacterEncoding("UTF-8");

        String studentId = req.getParameter("id"); // Вземаме номера от URL-а

        try {
            RegistrationList list = new RegistrationList(DataStore.getById(studentId));
            JAXBContext context = JAXBContext.newInstance(RegistrationList.class);
            context.createMarshaller().marshal(list, resp.getWriter());
        } catch (Exception e) {
            resp.setStatus(500);
        }
    }
}