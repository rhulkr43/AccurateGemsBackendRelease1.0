package com.pratham.Repositpry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.pratham.Model.User;

@Repository
public interface LoginRepository extends JpaRepository<User,Long>{

	 @Query(value = "SELECT * FROM users WHERE mobile=?",nativeQuery = true)
     public Optional<User> findByMobile(String mobile);
	 @Query(value = "SELECT * FROM users WHERE parent=?",nativeQuery = true)
     public List<User> findByVendorid(String vendorid);
	 @Query(value = "SELECT * FROM users WHERE user_id IN(:userId)",nativeQuery = true)
     public List<User> findByListUser(List<Long> userId);
	 @Query(value = "SELECT * FROM users WHERE user_id=?",nativeQuery = true)
     public List<User> findByUserId(String UserId);
	 @Query(value = "SELECT * FROM users WHERE adharcard_pencard=?",nativeQuery = true)
     public Optional<User> findByAdharCard(String adharcard);
	 @Query(value = "SELECT * FROM users WHERE register_type_value=?",nativeQuery = true)
     public Optional<User> findByregistertypevalue(String registertypevalue);
	 @Query(value="select * from `users` WHERE user_id NOT in(select user_id from supiler where supiler_id=?) and parent=?",nativeQuery=true)
	 public List<User> findProductAccessUser(long userId);
	 @Query(value = "SELECT * FROM users WHERE user_id=?",nativeQuery = true)
     public Optional<User> getByUserId(String UserId);
	 @Query(value = "SELECT * FROM users WHERE token=:token",nativeQuery = true)
     public Optional<User> findByMobileToken(String token);
}
