package org.game.kafka.consumer;

import org.game.dto.Token;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@KafkaListener(id = "multiGroup", topics = "multitype")
public class KafkaConsumer {

    @KafkaHandler
    void listener(Token data) {
        System.out.println("!!!!!!!!!!!!!" + data);
    }
}
