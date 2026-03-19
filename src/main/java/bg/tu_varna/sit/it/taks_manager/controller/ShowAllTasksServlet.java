package bg.tu_varna.sit.it.taks_manager.controller;

import bg.tu_varna.sit.it.taks_manager.common.XmlParser;
import bg.tu_varna.sit.it.taks_manager.model.Tasks;
import bg.tu_varna.sit.it.taks_manager.repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/tasks")
public class ShowAllTasksServlet extends TaskHttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            resp.setContentType("text/xml");
            Tasks tasks = repository.getTasks();
            xmlParser.writeToXml(resp.getWriter(), tasks);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
