package com.pratham.shape.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pratham.shape.Model.Shape;

public interface ShapeRepository extends JpaRepository<Shape,Long>{

}
