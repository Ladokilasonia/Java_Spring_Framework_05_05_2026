package com.lado.htpProject.repositories;

import com.lado.htpProject.dtos.ProductStats;
import com.lado.htpProject.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT NEW com.lado.htpProject.dto.ProductStats(p.category, AVG(p.price)) " +
            "FROM Product p GROUP BY p.category")
    List<ProductStats> getProductStatsByCategory();
}