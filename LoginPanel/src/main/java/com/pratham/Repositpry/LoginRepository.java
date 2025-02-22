package com.pratham.Repositpry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.pratham.Model.User;

@Repository
public interface LoginRepository extends CrudRepository<User,Long>{

	 @Query(value = "SELECT * FROM users WHERE mobile=?",nativeQuery = true)
     public Optional<User> findByMobile(String mobile);
	 @Query(value = "SELECT * FROM users WHERE parent=?",nativeQuery = true)
     public List<User> findByVendorid(String vendorid);
	 @Query(value = "SELECT * FROM users WHERE user_id=?",nativeQuery = true)
     public List<User> findByUserId(String UserId);
	 @Query(value = "SELECT * FROM users WHERE adharcard_pencard=?",nativeQuery = true)
     public Optional<User> findByAdharCard(String adharcard);
	 @Query(value = "SELECT * FROM users WHERE register_type_value=?",nativeQuery = true)
     public Optional<User> findByregistertypevalue(String registertypevalue);
}
