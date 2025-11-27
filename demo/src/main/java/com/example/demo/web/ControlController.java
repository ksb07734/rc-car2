package com.example.demo.web;

import org.springframework.web.bind.annotation.*;
import com.fazecast.jSerialComm.*;

@RestController
@RequestMapping("/control")
public class ControlController {

    // 아두이노 / ESP32 와 연결된 포트 지정 (시리얼 포트 이름 확인!)
    private static final String PORT_NAME = "COM4"; // ⚠️ 네 PC에서 포트 이름 확인 (예: COM5, /dev/ttyUSB0 등)
    private static final int BAUD_RATE = 9600;

    @GetMapping("/{cmd}")
    public String sendCommand(@PathVariable String cmd) {
        try {
            SerialPort port = SerialPort.getCommPort(PORT_NAME);
            port.setBaudRate(BAUD_RATE);

            if (!port.isOpen()) port.openPort();

            // 명령 전송
            port.getOutputStream().write(cmd.getBytes());
            port.getOutputStream().flush();
            port.closePort();

            System.out.println("명령 전송됨: " + cmd);
            return "OK: " + cmd;

        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR: " + e.getMessage();
        }
    }
}
