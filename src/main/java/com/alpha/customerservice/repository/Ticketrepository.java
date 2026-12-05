package com.alpha.customerservice.repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.customerservice.entity.Customer;
import com.alpha.customerservice.entity.Ticket;

@Repository
public interface Ticketrepository extends JpaRepository<Ticket, Long> {


	public List<Ticket> findByCustomer(Customer customer);

	public List<Ticket> findByCustomerAndDateGreaterThanEqual(Customer customer, LocalDate now);


}
