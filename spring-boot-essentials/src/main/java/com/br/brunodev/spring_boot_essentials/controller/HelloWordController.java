package com.br.brunodev.spring_boot_essentials.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController//Sempre usar por conta de ser uma ApiRest
@RequestMapping("/v1/hello")// Isso seria a rota dela ,pra fazer os metodos no postMan
public class HelloWordController {

    @GetMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public String get(@PathVariable("id") String id) {
        return "Hello World GET" + id;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public String get1(@RequestParam(value = "name")@NotEmpty String name) {
        return "Hello World "+ name;
    }

    @PostMapping(consumes = "text/plain")
    public String post(@RequestBody String name) {
        return "Hello " + name;
    }

}
