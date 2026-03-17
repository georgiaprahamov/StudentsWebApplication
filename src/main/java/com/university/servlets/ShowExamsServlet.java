package com.university.servlets;

import com.university.model.RegistrationList;
import com.university.store.DataStore;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBContext;
import java.io.IOException;

@WebServlet("/exams/show")
public class ShowExamsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/xml");
        resp.setCharacterEncoding("UTF-8");
        try {
            // Вземаме подредения списък и го превръщаме в XML
            RegistrationList list = new RegistrationList(DataStore.getAllSorted());
            JAXBContext context = JAXBContext.newInstance(RegistrationList.class);
            context.createMarshaller().marshal(list, resp.getWriter());
        } catch (Exception e) {
            resp.setStatus(500);
        }
    }
}