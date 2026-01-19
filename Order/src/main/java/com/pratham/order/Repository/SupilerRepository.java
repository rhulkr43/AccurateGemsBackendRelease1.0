package com.pratham.order.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.order.Entity.Supiler;


@Repository
public interface SupilerRepository  extends JpaRepository<Supiler,Long>{
@Query(nativeQuery=true,value="select * from supiler  where supiler_id=:supilerId and user_id=:userId and product_name=:pname")
	public Optional<Supiler> findValidateSupiller(long supilerId,long userId,String pname);

}
