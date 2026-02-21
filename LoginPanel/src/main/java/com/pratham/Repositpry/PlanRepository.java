package com.pratham.Repositpry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pratham.Model.Plane;

public interface PlanRepository extends JpaRepository<Plane, Long> {
    Optional<Plane> findByName(String name);
}
