package com.mani.catalog.repository;

import com.mani.catalog.model.IceCream;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IceCreamRepository extends JpaRepository<IceCream, Long> {
    // We don't need to write any code here!
}