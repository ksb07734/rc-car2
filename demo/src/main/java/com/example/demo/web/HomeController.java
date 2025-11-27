// src/main/java/com/example/demo/web/HomeController.java
package com.example.demo.web;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {
    @GetMapping("/")
    public String joinForm() {
        return "join";
    }

    @PostMapping("/join")
    public String join(@RequestParam String name, HttpSession session) {
        session.setAttribute("userName", name);
        return "redirect:/control";
    }
}
