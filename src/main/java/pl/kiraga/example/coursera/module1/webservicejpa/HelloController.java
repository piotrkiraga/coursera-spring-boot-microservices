package pl.kiraga.example.coursera.module1.webservicejpa;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${message}")
    private String message;

    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot World!";
    }

    @GetMapping("/env")
    public String env() {
        return message;
    }

}
