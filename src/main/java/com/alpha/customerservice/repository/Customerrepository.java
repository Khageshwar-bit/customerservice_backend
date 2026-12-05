package com.alpha.customerservice.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.alpha.customerservice.entity.Customer;

@Repository
public interface Customerrepository extends JpaRepository<Customer, Long>{

	public Optional<Customer> findByPhoneno( long phoneno); 
}
