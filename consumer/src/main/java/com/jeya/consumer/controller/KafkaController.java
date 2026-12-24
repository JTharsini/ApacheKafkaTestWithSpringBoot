package com.jeya.consumer.controller;

import com.jeya.consumer.model.Course;
import com.jeya.consumer.service.KafkaConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {
    @Autowired
    private KafkaConsumerService kafkaConsumerService;

    @PostMapping("/add-course")
    public ResponseEntity<String> addCourse(@RequestBody Course course)
    {
        String response = kafkaConsumerService.sendMessage(course);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
