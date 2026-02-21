package com.pratham.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.Model.Plane;
import com.pratham.Model.Subscription;
import com.pratham.Repositpry.PlanRepository;
import com.pratham.Repositpry.SubscriptionRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriptionService {
	
	  private final   PlanRepository planRepo;
	
	    private final   SubscriptionRepository subRepo;
	   
	    public SubscriptionService(PlanRepository planRepo,SubscriptionRepository subRepo) {
	        this.planRepo = planRepo;
	        this.subRepo=subRepo;
	    }
    public Subscription activateSubscription(Long userId, String planName) {
System.out.println("planName"+planName);
    	   Plane plan = planRepo.findByName(planName)
                   .orElseThrow(() -> new RuntimeException("Plan not found"));

        // deactivate old subscription if exists
    	subRepo.findByUserIdAndActiveTrue(userId).ifPresent(oldSub -> {
            oldSub.setActive(false);
            subRepo.save(oldSub);
        });

        Subscription subscription = new Subscription();
        subscription.setUserId(userId);
        subscription.setPlanName(planName);
        subscription.setStartDate(LocalDate.now());
        subscription.setEndDate(LocalDate.now().plusDays(plan.getDurationDays()));
        subscription.setActive(true);
        subscription.setPlan(plan);
        return subRepo.save(subscription);
    }
    
    public Subscription getByuserId(Long userId) {
    	return subRepo.findByUserIdAndActiveTrue(userId).get();
    }
    public boolean isSubscriptionActive(Long userId) {
        return subRepo.findByUserIdAndActiveTrue(userId)
                .filter(sub -> sub.getEndDate().isAfter(LocalDate.now()))
                .isPresent();
    }

	public List<Plane> getPlaneList() {
	
		return planRepo.findAll();
	}
}

