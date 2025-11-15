package com.kancode.kancart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kancode.kancart.entity.Order;

public interface OrderRepository extends JpaRepository<Order,Long>{

}
