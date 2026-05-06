package com.deluce.backend.web;

import com.deluce.backend.config.ForMeProperties;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    private final ForMeProperties props;

    public HealthController(ForMeProperties props) {
        this.props = props;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("ok", true, "dataDir", props.getDataDir());
    }
}
