package org.game.controller;

import org.game.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/user")
public class UserController {

    @Autowired
    private JwtService jwtService;

    @GetMapping
    public String getUsername(@RequestHeader("Authorization") String token) {
        return jwtService.extractUserName(token);
    }
}
