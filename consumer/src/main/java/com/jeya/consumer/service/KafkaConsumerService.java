package com.jeya.consumer.service;

import com.jeya.consumer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;

public class KafkaConsumerService {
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
