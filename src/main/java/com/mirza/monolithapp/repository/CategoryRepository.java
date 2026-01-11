package com.mirza.monolithapp.repository;

import com.mirza.monolithapp.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
