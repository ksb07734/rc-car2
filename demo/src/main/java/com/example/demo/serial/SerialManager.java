package com.example.demo.serial;

import com.fazecast.jSerialComm.SerialPort;
import org.springframework.stereotype.Component;

@Component
public class SerialManager {

    private SerialPort serialPort;

    public SerialManager() {
        // 아두이노가 연결된 실제 포트명으로 수정
        serialPort = SerialPort.getCommPort("COM4");
        serialPort.setBaudRate(9600);

        if (serialPort.openPort()) {
            System.out.println("✅ 시리얼 포트 연결됨: " + serialPort.getSystemPortName());
        } else {
            System.out.println("❌ 시리얼 포트 열기 실패. 포트가 사용 중일 수 있습니다.");
        }
    }

    public void send(String cmd) {
        if (serialPort != null && serialPort.isOpen()) {
            String msg = cmd + "\n";  // 아두이노는 '\n' 기준으로 명령 파싱
            byte[] bytes = msg.getBytes();
            serialPort.writeBytes(bytes, bytes.length);
            System.out.println("📤 명령 전송: " + cmd);
        } else {
            System.out.println("❌ 포트가 열려있지 않아 명령을 보낼 수 없습니다.");
        }
    }
}


