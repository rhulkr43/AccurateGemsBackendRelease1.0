package com.advance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.advance.entity.TokenAdvance;

@Repository
public interface TokenAdvanceRepo extends JpaRepository<TokenAdvance,Long>{

	 List<TokenAdvance> findByAdminId(Long adminId);
	 List<TokenAdvance> findByUserId(Long userId);
	 Optional<TokenAdvance> findByToken(String token);
	 List<TokenAdvance> findByAdminIdAndUserId(Long adminId, Long userId);
}
