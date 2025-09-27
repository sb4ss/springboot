package vitalingo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldRestController {

    @GetMapping("/hello")
    public String helloWorld(){
        return "Hola desde SptringBoot ruta /";
    }
}
