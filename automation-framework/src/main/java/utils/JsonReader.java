package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.File;
import java.io.IOException;

public class JsonReader {
private static ObjectMapper mapper = new ObjectMapper();
    
    public static JsonNode readJson(String filePath) {
        try {
            return mapper.readTree(new File(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON file: " + filePath, e);
        }
    }
    
    public static String getValue(String filePath, String key) {
        JsonNode node = readJson(filePath);
        return node.get(key).asText();
    }
}
