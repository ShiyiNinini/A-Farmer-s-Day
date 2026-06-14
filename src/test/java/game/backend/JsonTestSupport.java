package game.backend;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

final class JsonTestSupport {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonTestSupport() {
    }

    static <T> T read(String json, Class<T> type) throws IOException {
        return MAPPER.readValue(json, type);
    }

    static String write(Object value) throws IOException {
        return MAPPER.writeValueAsString(value);
    }

    static long readLong(String json, String fieldName) throws IOException {
        JsonNode node = MAPPER.readTree(json);
        return node.get(fieldName).asLong();
    }
}
