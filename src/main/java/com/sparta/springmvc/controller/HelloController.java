package com.sparta.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    @ResponseBody
    public String hello() {
        return "Hello world";
    }

    @GetMapping("/get")
    @ResponseBody
    public String get() {
        return "Get method 요청";
    }

    @PostMapping("/hello")
    @ResponseBody
    public String post() {
        return "POST method 요청";
    }

    @PutMapping("/put")
    @ResponseBody
    public String put() {
        return "PUt method 요청";
    }

    @DeleteMapping("/delete")
    @ResponseBody
    public String delete() {
        return "delete method 요청";
    }
}
