package com.self.appreciation.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    @PreAuthorize("hasAuthority('SCOPE_message:read')")
    @GetMapping("/message")
    public String message() {
        return "hello world";
    }
}
