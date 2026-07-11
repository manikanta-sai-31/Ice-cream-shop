package com.mani.catalog.service;

import com.mani.catalog.model.IceCream;
import com.mani.catalog.repository.IceCreamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IceCreamService {

    @Autowired
    private IceCreamRepository repository;

    // Business Logic: Get all ice creams
    public List<IceCream> getAllIceCreams() {
        return repository.findAll();
    }

    // Business Logic: Sell an ice cream (Check stock first!)
    public String sellIceCream(Long id) {
        IceCream iceCream = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ice Cream not found!"));

        if (iceCream.getStockQuantity() > 0) {
            iceCream.setStockQuantity(iceCream.getStockQuantity() - 1);
            repository.save(iceCream); // Save the updated stock
            return "Sold! Enjoy your " + iceCream.getName();
        } else {
            return "Sorry, that flavor is out of stock!";
        }
    }
}