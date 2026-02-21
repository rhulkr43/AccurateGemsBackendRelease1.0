package com.pratham.Repositpry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pratham.Model.Subscription;

import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    Optional<Subscription> findByUserIdAndActiveTrue(Long userId);
}
