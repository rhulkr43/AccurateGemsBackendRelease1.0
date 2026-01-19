package com.pratham.product.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pratham.product.Entity.Supiler;


public interface SupilerRepository extends JpaRepository<Supiler,Long> {
	
	@Query(nativeQuery=true,value="SELECT DISTINCT(s.supiler_id),s.user_id FROM supiler AS s WHERE s.user_id IN ( SELECT supiler_id FROM supiler WHERE user_id = :userId ) AND s.is_active = 0")
	public List<Supiler> findMappingByUserIdAndSupiller(long userId);
	
	@Query(nativeQuery=true,value="SELECT s.* FROM supiler AS s WHERE s.user_id IN(:userId)")
	public List<Supiler> findMappingBySupiler(@Param("userId") List<Long> userId);
	@Query(nativeQuery=true,value="SELECT s.* FROM supiler AS s WHERE s.user_id IN(:userId)")
	public List<Supiler> findMappingBySupilerTest(@Param("userId") List<Long> userId);
	
	@Query(value="SELECT s FROM supiler s WHERE s.user_id IN :ids AND s.product_name IN :productNames",nativeQuery=true)
	List<Supiler> findBySupilerIdAndProductNames(
	    @Param("ids") List<Long> ids,
	    @Param("productNames") List<String> productNames
	);
	
	@Query(value="SELECT s FROM supiler s WHERE s.supiler_id=:id AND s.product_name=:cat",nativeQuery=true)
	List<Supiler> findByValidateIsAdmin(
	    @Param("id") Long id,
	    @Param("cat") String cat
	);

	@Query(value="SELECT s.* from supiler s WHERE s.supiler_id=:supilerId AND s.product_name=:cat AND s.user_id=:userId and is_active=true", nativeQuery = true)
	Optional<Supiler> findByValidateIsAdminForOrder(
	    @Param("supilerId") Long supilerId,
	    @Param("cat") String cat,
	    @Param("userId") Long userId
	);
	@Query(
			  value = "SELECT * FROM supiler s WHERE s.user_id IN (SELECT supiler_id FROM supiler WHERE user_id = :id) AND s.product_name = :cat AND s.supiler_id = :SupilerId",
			  nativeQuery = true
			)
			List<Supiler> findByValidateIsAdminAdmin(
			    @Param("id") Long id,
			    @Param("cat") String cat,
			    @Param("SupilerId") Long SupilerId
			);

	@Query(nativeQuery=true,value="SELECT s.* FROM supiler AS s WHERE s.user_id=:userId")
	public List<Supiler> findSupillerMapping(@Param("userId") Long userId);
	
}
