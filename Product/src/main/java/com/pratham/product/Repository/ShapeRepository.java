package com.pratham.product.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.product.Entity.Shape;


@Repository
public interface ShapeRepository extends JpaRepository<Shape,Long>{

	 @Query(value = "SELECT * FROM shape WHERE name=?",nativeQuery = true)
	 public Optional<Shape> getByName(String name);
}
