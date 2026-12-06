package org.biller.modules.user.controller;

import org.biller.modules.user.dto.RegisterRequest;
import org.biller.modules.user.dto.RegisterResponse;
import org.biller.modules.user.model.User;
import org.biller.modules.user.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class RegisterController {
    private final UserService userService;

    public RegisterController(UserService service){
        this.userService = service;
    }

    @PostMapping("/register")
    public RegisterResponse registerUser(@Valid @RequestBody RegisterRequest request) {
        User user = this.userService.register(request.username(), request.email(), request.password(), request.role().toString());

        return new RegisterResponse(
            "success",
            user.id()
        );
    }
}