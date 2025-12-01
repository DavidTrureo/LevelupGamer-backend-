package com.backend.cartapp.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.backend.cartapp.models.entities.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

    List<Product> findByIsFeaturedTrue();
    
}
