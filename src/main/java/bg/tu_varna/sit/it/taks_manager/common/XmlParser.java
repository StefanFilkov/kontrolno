package bg.tu_varna.sit.it.taks_manager.common;

import bg.tu_varna.sit.it.taks_manager.model.Task;
import bg.tu_varna.sit.it.taks_manager.model.Tasks;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.Reader;
import java.io.Writer;

public class XmlParser {
    public Task readFromXml(Reader reader) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Task.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        Task task = (Task) unmarshaller.unmarshal(reader);
        return task;
    }

    public void writeToXml(Writer writer, Task task) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Task.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.marshal(task, writer);
    }

    public void writeToXml(Writer writer, Tasks tasks) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Tasks.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.marshal(tasks, writer);
    }
}
