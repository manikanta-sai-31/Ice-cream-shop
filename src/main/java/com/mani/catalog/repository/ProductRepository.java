package com.mani.catalog.repository;

import com.mani.catalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    // That's it! You now have built-in methods for:
    // .save() - Create/Update
    // .findAll() - Read All
    // .findById() - Read One
    // .deleteById() - Delete
}