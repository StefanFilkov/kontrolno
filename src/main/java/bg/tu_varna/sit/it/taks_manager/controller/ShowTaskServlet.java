package bg.tu_varna.sit.it.taks_manager.controller;

import bg.tu_varna.sit.it.taks_manager.common.XmlParser;
import bg.tu_varna.sit.it.taks_manager.model.Task;
import bg.tu_varna.sit.it.taks_manager.repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/tasks/view")
public class ShowTaskServlet extends TaskHttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Task task = repository.findById(id);
            xmlParser.writeToXml(resp.getWriter(), task);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
