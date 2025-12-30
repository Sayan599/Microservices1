package com.example.Accounts.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class AccountsController {

    @GetMapping("/helloworld")
    public String getHelloWorld(){
        return "Hello World!";
    }

}
