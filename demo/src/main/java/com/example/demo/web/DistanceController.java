package com.example.demo.web;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DistanceController {

    @PostMapping("/distance")
    public String receiveDistance(@RequestBody DistancePayload payload) {
        System.out.println("Front: " + payload.getFront());
        System.out.println("Rear: " + payload.getRear());
        return "OK";
    }

    static class DistancePayload {
        private List<Integer> front;
        private List<Integer> rear;

        public List<Integer> getFront() {
            return front;
        }

        public void setFront(List<Integer> front) {
            this.front = front;
        }

        public List<Integer> getRear() {
            return rear;
        }

        public void setRear(List<Integer> rear) {
            this.rear = rear;
        }
    }
}
