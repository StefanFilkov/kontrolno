package bg.tu_varna.sit.it.taks_manager.controller;

import bg.tu_varna.sit.it.taks_manager.common.XmlParser;
import bg.tu_varna.sit.it.taks_manager.repository.TaskRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;

public class TaskHttpServlet extends HttpServlet {
    protected TaskRepository repository;
    protected XmlParser xmlParser;

    @Override
    public void init() throws ServletException {
        super.init();
        repository = TaskRepository.getInstance();
        xmlParser = new XmlParser();
    }
}
