package com.pratham.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.pratham.Model.Plane;
import com.pratham.Model.Subscription;
import com.pratham.Service.SubscriptionService;

@RestController
@RequestMapping("/api/subscription")
public class SubscriptionController {

    private final SubscriptionService service;
    private SubscriptionController(SubscriptionService service) {
    	this.service=service;
    }

    @PostMapping("/activate")
    public Subscription activate(
            @RequestParam Long userId,
            @RequestParam String planName) {

        return service.activateSubscription(userId, planName);
    }
    
    @GetMapping("/planeList")
    public List<Plane> PlaneList() {

        return service.getPlaneList();
    }
    
    @GetMapping("/isSubscriptionActive/{userId}")
    public Subscription isSubscriptionActive(@PathVariable("userId") Long userId) {
    	if(service.isSubscriptionActive(userId)) {
    		return service.getByuserId(userId);
    	}else {
    		return null;
    	}
    }
}
