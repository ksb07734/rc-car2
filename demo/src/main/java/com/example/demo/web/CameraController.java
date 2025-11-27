package com.example.demo.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CameraController {

    @GetMapping("/camera")
    public String cameraPage(Model model) {
        // ⚠️ 여기를 네 ESP32-CAM IP로 바꿔
        String cameraStreamUrl = "http://192.168.0.14/stream";
        model.addAttribute("cameraUrl", cameraStreamUrl);
        return "camera";
    }
}
