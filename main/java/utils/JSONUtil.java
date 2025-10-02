package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JSONUtil {

    public static List<String> readNames(String filePath) {
        List<String> data = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper();
        try {
            JsonNode root = mapper.readTree(new File(filePath));
            for (JsonNode node : root) {
                data.add(node.get("name").asText());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
}
