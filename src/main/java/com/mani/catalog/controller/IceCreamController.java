package com.mani.catalog.controller;

import com.mani.catalog.model.IceCream;
import com.mani.catalog.service.IceCreamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ice-creams")
public class IceCreamController {

    @Autowired
    private IceCreamService service;

    // Endpoint to see all flavors: GET http://localhost:8080/api/ice-creams
    @GetMapping
    public List<IceCream> getAll() {
        return service.getAllIceCreams();
    }

    // Endpoint to buy: POST http://localhost:8080/api/ice-creams/buy/1
    @PostMapping("/buy/{id}")
    public String buyIceCream(@PathVariable Long id) {
        return service.sellIceCream(id);
    }
    // This is the locked door
    @PostMapping("/admin/add")
    public String addIceCream(@RequestBody IceCream iceCream) {
        return "Admin badge accepted! You added: " + iceCream.getName();
    }
}