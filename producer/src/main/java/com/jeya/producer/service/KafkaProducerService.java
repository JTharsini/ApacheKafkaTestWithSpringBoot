package com.jeya.producer.service;

import com.jeya.producer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    // send the data to kafka: kafka template
    @Autowired
    private KafkaTemplate<String, Course> kafkaTemplate;

    public String sendMessage(Course course)
    {
        // send to partition named course
        kafkaTemplate.send("jeya", "course", course);
        return "Course message sent to Kafka server";
    }
}
