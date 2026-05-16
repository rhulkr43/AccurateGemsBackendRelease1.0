package com.certificate.certificate.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.certificate.certificate.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long>{


}
