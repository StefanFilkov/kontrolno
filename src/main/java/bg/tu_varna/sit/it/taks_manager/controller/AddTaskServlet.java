package bg.tu_varna.sit.it.taks_manager.controller;

import bg.tu_varna.sit.it.taks_manager.common.XmlParser;
import bg.tu_varna.sit.it.taks_manager.model.Task;
import bg.tu_varna.sit.it.taks_manager.repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBException;

import java.io.IOException;

@WebServlet("/tasks/add")
public class AddTaskServlet extends TaskHttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setCharacterEncoding("UTF-8");
            resp.setContentType("text/xml");
            Task task = xmlParser.readFromXml(req.getReader());
            if (repository.create(task)) {
                xmlParser.writeToXml(resp.getWriter(), task);
            }
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }
}
