package com.example.DynamicQueryDemo.util;

import com.beyt.jdq.core.deserializer.BasicDeserializer;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.TimeZone;

@Component
public class DateTimeDeserializer extends BasicDeserializer {

    @Override
    public <T> T deserialize(Object value, Class<T> clazz) throws Exception {
        if (clazz.isAssignableFrom(Date.class)) {
            if (value instanceof Date date) {
                return (T) date;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setTimeZone(TimeZone.getTimeZone("UTC"));

            return (T) sdf.parse(value.toString());
        }
        if (clazz.isAssignableFrom(LocalDate.class)) {
            return (T) LocalDate.parse(value.toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }

        return super.deserialize(value, clazz);
    }
}

