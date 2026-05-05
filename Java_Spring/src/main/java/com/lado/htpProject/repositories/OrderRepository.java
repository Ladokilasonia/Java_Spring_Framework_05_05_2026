package com.lado.htpProject.repositories;

import com.lado.htpProject.Enums.OrderStatus;
import com.lado.htpProject.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("SELECT o FROM Order o WHERE LOWER(o.customerName) LIKE LOWER(CONCAT('%', ?1, '%')) " +
            "AND o.status = ?2 ORDER BY o.createdAt DESC")
    List<Order> findOrdersCustom(String customerName, OrderStatus status);
}
