package org.game.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.game.dto.Token;
import org.game.kafka.producer.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SecurityRequirement(name = "Authorization")
@RestController
@RequestMapping("/working")
public class ControllerWorking {

    @Autowired
    public KafkaProducer kafkaProducer;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public void echo() {
        Token token = new Token();
        token.setValue("123456");
        kafkaProducer.sendMessage("multitype", token);
    }
}
