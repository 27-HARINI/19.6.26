package com.example.Hello;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
@CrossOrigin(origins="http://localhost:3000")
public class HelloController
{
    @Autowired
    HelloService helloService;
    @GetMapping("/hello/{num}")
    public String sayHello(@PathVariable int num) {
        return helloService.printTable(num);
    }
}
