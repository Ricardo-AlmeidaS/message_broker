package br.com.devricsantos.kafkaexemplo;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class HelloConsumer {

    @KafkaListener(topics = "Hello", groupId = "group-1")
    public void receiveMessage(String message) {
        System.out.println("Consumer message: " + message);
    }
}
