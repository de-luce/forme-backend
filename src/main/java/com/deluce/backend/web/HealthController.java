package com.deluce.backend.web;

import com.deluce.backend.config.ForMeProperties;
import com.deluce.backend.entity.HealthResponse;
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
    public HealthResponse health() {
        return new HealthResponse(true, props.getDataDir());
    }
}
