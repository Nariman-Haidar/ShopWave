package shopwave.userservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from ShopWave User Service!";
    }
    @GetMapping("/error-test")
    public String errorTest() {
        throw new IllegalArgumentException("This is a test error for ProblemDetail");
    }
}