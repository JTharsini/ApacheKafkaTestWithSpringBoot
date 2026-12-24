package com.jeya.consumer.service;

import com.jeya.consumer.model.Course;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    private String message;
    // receive the data from kafka: kafka listener
    @KafkaListener(topics="jeya", groupId="course-group")
    public Course receiveMessage(Course course)
    {
        message = course + " got the data from Kafka";
        System.out.println(message);
        return course;
    }

    public String getMessage()
    {
        return message;
    }
}
