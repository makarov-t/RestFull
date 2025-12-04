package ru.netology.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import ru.netology.model.UserProfile;
import ru.netology.model.User;
import ru.netology.model.Order;

import java.util.List;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/user/{userId}")
    public UserProfile getUserProfile(@PathVariable Long userId) {
        User user = restTemplate.getForObject(
                "http://localhost:8081/api/users/" + userId, User.class);
        Order order = restTemplate.getForObject(
                "http://localhost:8082/api/orders/by-user/" + userId, Order.class);

        UserProfile profile = new UserProfile();
        profile.setUser(user);
        profile.setOrders(List.of(order));
        return profile;
    }
}