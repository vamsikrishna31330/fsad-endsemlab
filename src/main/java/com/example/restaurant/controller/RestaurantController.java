package com.example.restaurant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.restaurant.entity.Restaurant;
import com.example.restaurant.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    @Autowired
    private RestaurantService service;

    // POST Method
    @PostMapping("/add")
    public Restaurant addRestaurant(
            @RequestBody Restaurant restaurant) {

        return service.saveRestaurant(restaurant);
    }

    // GET Method
    @GetMapping("/all")
    public List<Restaurant> getAllRestaurants() {

        return service.getAllRestaurants();
    }
}