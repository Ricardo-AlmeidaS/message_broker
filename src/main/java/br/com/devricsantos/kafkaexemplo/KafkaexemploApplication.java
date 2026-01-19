package br.com.devricsantos.kafkaexemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class KafkaexemploApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaexemploApplication.class, args);
	}

}

@RestController
@RequestMapping("/kafka")
class HelloController {

    private final HelloProducer helloProducer;

    public HelloController(HelloProducer helloProducer) {
        this.helloProducer = helloProducer;
    }

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name) {
        helloProducer.sendMessage("Hello, " + name);
        return "OK";
    }
}
