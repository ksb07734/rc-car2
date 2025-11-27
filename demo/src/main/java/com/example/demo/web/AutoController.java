package com.example.demo.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.AutoService;

@RestController
@RequestMapping("/auto")
public class AutoController {

    private final AutoService autoService;

    public AutoController(AutoService autoService) {
        this.autoService = autoService;
    }

    @PostMapping("/start")
    public ResponseEntity<String> startAuto() {
        autoService.startAuto();
        return ResponseEntity.ok("자동 주행을 시작했습니다.");
    }

    @PostMapping("/stop")
    public ResponseEntity<String> stopAuto() {
        autoService.stopAuto();
        return ResponseEntity.ok("자동 주행을 정지했습니다.");
    }
}
