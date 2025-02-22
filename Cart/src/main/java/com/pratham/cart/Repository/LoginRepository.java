package com.pratham.cart.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.pratham.cart.Entity.User;


@Repository
public interface LoginRepository extends CrudRepository<User,Long>{


}
