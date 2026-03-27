package com.obdx.accelerator.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.obdx.accelerator.dto.FieldMapping;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ApiParserService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<FieldMapping> parseJsonToFields(String jsonString) throws Exception {
        JsonNode rootNode = objectMapper.readTree(jsonString);
        List<FieldMapping> fields = new ArrayList<>();

        if (rootNode.isArray() && rootNode.size() > 0) {
            rootNode = rootNode.get(0);
        }

        Iterator<Map.Entry<String, JsonNode>> fieldIterator = rootNode.fields();
        while (fieldIterator.hasNext()) {
            Map.Entry<String, JsonNode> entry = fieldIterator.next();
            String fieldName = entry.getKey();
            JsonNode value = entry.getValue();

            String fieldType = detectFieldType(value);
            String uiComponent = mapToUiComponent(fieldName, fieldType);
            String label = camelCaseToLabel(fieldName);
            boolean required = isLikelyRequired(fieldName);
            String validation = getValidation(fieldName, fieldType);

            fields.add(new FieldMapping(fieldName, fieldType, uiComponent, label, required, validation));
        }

        return fields;
    }

    private String detectFieldType(JsonNode node) {
        if (node.isInt() || node.isLong()) return "number";
        if (node.isDouble() || node.isFloat()) return "decimal";
        if (node.isBoolean()) return "boolean";
        if (node.isArray()) return "array";
        if (node.isObject()) return "object";
        String text = node.asText().toLowerCase();
        if (text.matches("\\d{4}-\\d{2}-\\d{2}.*")) return "date";
        if (text.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) return "email";
        return "string";
    }

    private String mapToUiComponent(String fieldName, String fieldType) {
        String lower = fieldName.toLowerCase();
        if (lower.contains("date") || fieldType.equals("date")) return "datepicker";
        if (lower.contains("email") || fieldType.equals("email")) return "email-input";
        if (lower.contains("phone") || lower.contains("mobile")) return "phone-input";
        if (lower.contains("password")) return "password-input";
        if (lower.contains("description") || lower.contains("remarks") || lower.contains("note")) return "textarea";
        if (lower.contains("type") || lower.contains("status") || lower.contains("category")) return "dropdown";
        if (lower.contains("active") || lower.contains("enabled") || fieldType.equals("boolean")) return "toggle";
        if (fieldType.equals("number") || fieldType.equals("decimal")) return "number-input";
        if (lower.contains("amount") || lower.contains("balance")) return "currency-input";
        return "text-input";
    }

    private String camelCaseToLabel(String camelCase) {
        String result = camelCase.replaceAll("([A-Z])", " $1");
        return result.substring(0, 1).toUpperCase() + result.substring(1);
    }

    private boolean isLikelyRequired(String fieldName) {
        String lower = fieldName.toLowerCase();
        return lower.contains("id") || lower.contains("name") || lower.contains("number")
                || lower.contains("account") || lower.contains("email");
    }

    private String getValidation(String fieldName, String fieldType) {
        String lower = fieldName.toLowerCase();
        if (lower.contains("email")) return "email";
        if (lower.contains("phone") || lower.contains("mobile")) return "pattern:[0-9]{10}";
        if (lower.contains("account") && lower.contains("number")) return "pattern:[0-9]{9,18}";
        if (fieldType.equals("number")) return "min:0";
        return "none";
    }
}
