package com.deluce.backend.service;

import com.deluce.backend.config.ForMeProperties;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class JsonFileStorageService {

    private static final String WATCH_FILE = "forme-watch.json";
    private static final String WORK_FILE = "forme-work.json";

    private final Path dataDir;
    private final ObjectMapper mapper;

    public JsonFileStorageService(ForMeProperties props, ObjectMapper mapper) {
        this.dataDir = Path.of(props.getDataDir()).toAbsolutePath().normalize();
        this.mapper = mapper;
    }

    private Path watchPath() {
        return dataDir.resolve(WATCH_FILE);
    }

    private Path workPath() {
        return dataDir.resolve(WORK_FILE);
    }

    public void ensureDataDir() throws IOException {
        Files.createDirectories(dataDir);
    }

    public ArrayNode readWatch() throws IOException {
        ensureDataDir();
        Path p = watchPath();
        if (!Files.isRegularFile(p)) {
            return mapper.createArrayNode();
        }
        JsonNode root = mapper.readTree(p.toFile());
        if (!root.isArray()) {
            return mapper.createArrayNode();
        }
        return (ArrayNode) root;
    }

    public void writeWatch(ArrayNode array) throws IOException {
        ensureDataDir();
        atomicWrite(watchPath(), mapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(array));
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> readWorkYear(String year) throws IOException {
        ensureDataDir();
        Path p = workPath();
        if (!Files.isRegularFile(p)) {
            return Map.of();
        }
        JsonNode root = mapper.readTree(p.toFile());
        if (!root.isObject()) {
            return Map.of();
        }
        JsonNode y = root.get(year);
        if (y == null || !y.isObject()) {
            return Map.of();
        }
        Map<String, Object> out = new HashMap<>();
        Iterator<String> it = y.fieldNames();
        while (it.hasNext()) {
            String k = it.next();
            JsonNode v = y.get(k);
            if (v != null && v.isTextual()) {
                out.put(k, v.asText());
            } else if (v != null && v.isNumber()) {
                out.put(k, v.numberValue());
            } else if (v != null && !v.isNull()) {
                out.put(k, mapper.convertValue(v, Object.class));
            }
        }
        return out;
    }

    public void writeWorkYear(String year, Map<String, Object> payload) throws IOException {
        ensureDataDir();
        Path p = workPath();
        ObjectNode root;
        if (Files.isRegularFile(p)) {
            JsonNode existing = mapper.readTree(p.toFile());
            root = existing.isObject() ? (ObjectNode) existing : mapper.createObjectNode();
        } else {
            root = mapper.createObjectNode();
        }
        ObjectNode yearNode = mapper.createObjectNode();
        for (Map.Entry<String, Object> e : payload.entrySet()) {
            Object val = e.getValue();
            if (val == null) {
                continue;
            }
            if (val instanceof String s) {
                yearNode.put(e.getKey(), s);
            } else if (val instanceof Number n) {
                yearNode.put(e.getKey(), n.doubleValue());
            } else {
                yearNode.set(e.getKey(), mapper.valueToTree(val));
            }
        }
        root.set(year, yearNode);
        atomicWrite(p, mapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(root));
    }

    private void atomicWrite(Path target, byte[] bytes) throws IOException {
        Path tmp = target.resolveSibling(target.getFileName().toString() + ".tmp");
        Files.write(tmp, bytes);
        Files.move(tmp, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
    }
}
