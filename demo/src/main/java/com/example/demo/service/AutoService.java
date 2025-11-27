package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class AutoService {
    private volatile boolean running = false;

    // 자동 주행 시작
    public void startAuto() {
        running = true;
        // 여기에 실제 하드웨어 제어 로직을 넣어도 되고, Thread 등을 띄워도 됩니다.
    }

    // 자동 주행 중지
    public void stopAuto() {
        running = false;
        // 하드웨어 제어 종료 로직
    }

    // 자동 주행 상태 반환
    public boolean isRunning() {
        return running;
    }
}
