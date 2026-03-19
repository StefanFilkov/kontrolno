package bg.tu_varna.sit.it.taks_manager.common;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeAdapter extends XmlAdapter<String, LocalDateTime> {
    @Override
    public LocalDateTime unmarshal(String string) {
        return string != null ? LocalDateTime.parse(string) :  null;
    }

    @Override
    public String marshal(LocalDateTime localDateTime) {
        return localDateTime != null ? localDateTime.toString() :  null;
    }
}
