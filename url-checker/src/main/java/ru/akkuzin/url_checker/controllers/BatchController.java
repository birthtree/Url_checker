package ru.akkuzin.url_checker.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/batches")
public class BatchController {

    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }
}
