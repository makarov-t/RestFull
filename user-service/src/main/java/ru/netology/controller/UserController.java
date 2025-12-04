package ru.netology.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.model.User;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{userId}")
    public User getUser(@PathVariable Long userId) {
        User user = new User();
        user.setId(userId);
        user.setFullName("Иван Иванов");
        user.setDeliveryAddress("ул. Столичная, 123");
        user.setPhoneNumber("+71234567890");
        user.setEmail("ivan@example.com");

        return user;
    }
}
