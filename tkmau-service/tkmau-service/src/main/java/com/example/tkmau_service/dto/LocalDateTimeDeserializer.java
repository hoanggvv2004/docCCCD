package com.example.tkmau_service.dto;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

/**
 * Custom deserializer for LocalDateTime that handles variable-length fractional seconds.
 * Examples: "2026-04-08T16:21:50.952379" (6 digits) or "2026-04-08T16:21:50.952" (3 digits)
 */
public class LocalDateTimeDeserializer extends JsonDeserializer<LocalDateTime> {

    private static final DateTimeFormatter PARSER = new DateTimeFormatterBuilder()
            .append(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            .optionalStart()
            .appendFraction(ChronoField.NANO_OF_SECOND, 0, 9, true)
            .optionalEnd()
            .toFormatter();

    @Override
    public LocalDateTime deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String text = p.getText();
        if (text == null) {
            return null;
        }
        try {
            // Try parsing with the flexible formatter
            return LocalDateTime.parse(text, PARSER);
        } catch (Exception e) {
            // Fallback: try to parse as ISO_LOCAL_DATE_TIME if no fractional part
            try {
                return LocalDateTime.parse(text, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            } catch (Exception e2) {
                throw new IOException("Failed to parse LocalDateTime: " + text, e);
            }
        }
    }
}
