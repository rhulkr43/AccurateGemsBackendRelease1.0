package com.certificate.certificate.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.certificate.certificate.entity.Certicate;

@Repository
public interface CertificateRepository extends JpaRepository<Certicate,Long> {

	public List<Certicate> findByUserId(Long userId);
	public List<Certicate> findByAdminId(Long userId);
	public Optional<Certicate> findByNo(String no);
	
}
