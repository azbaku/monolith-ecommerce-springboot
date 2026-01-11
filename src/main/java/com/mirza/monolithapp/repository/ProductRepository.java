package com.mirza.monolithapp.repository;

import com.mirza.monolithapp.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {


}
