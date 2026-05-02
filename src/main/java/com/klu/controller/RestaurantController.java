package com.klu.controller;



import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klu.model.Restaurant;
import com.klu.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController 
{
    @Autowired
    private RestaurantService service;

    // POST → Add Restaurant
    @PostMapping("/add")
    public Restaurant addRestaurant(@RequestBody Restaurant r)
    {
        return service.addRestaurant(r);
    }

    // GET → Second operation
    @GetMapping("/all")
    public List<Restaurant> getAllRestaurants()
    {
        return service.getAllRestaurants();
    }
}