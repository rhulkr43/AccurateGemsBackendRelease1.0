package com.pratham.order;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.pratham.order.Entity.Order;
import com.pratham.order.Repository.OrderRepository;

@Service
public class OrderCleanupScheduler {

	@Autowired
	private OrderRepository orderRepository;
	  // Runs every 1 hour
    @Scheduled(cron = "0 0 * * * *")
    public void deleteOrdersWithZeroQuantity() {

       
        List<Order> orders = orderRepository.findAll();

        for (Order order : orders) {

            int totalQty = order.getOrderItems().size();

            if (totalQty == 0) {
            	orderRepository.delete(order);

            }
        }

    }
}
