package com.thalesfreitas.barber.barber_manager.controller.rest;

import com.thalesfreitas.barber.barber_manager.model.User;
import com.thalesfreitas.barber.barber_manager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> findAll() { return userService.findAll(); }
}