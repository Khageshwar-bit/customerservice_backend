package com.alpha.customerservice.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.customerservice.dto.BookseatsDTO;
import com.alpha.customerservice.dto.ConformticketconcentDTO;
import com.alpha.customerservice.dto.CustomerDTO;
import com.alpha.customerservice.dto.MovieDTO;
import com.alpha.customerservice.dto.Responsestructure;
import com.alpha.customerservice.dto.SeatDTO;
import com.alpha.customerservice.dto.ShowDTO;
import com.alpha.customerservice.dto.TheaterDTO;
import com.alpha.customerservice.entity.Customer;
import com.alpha.customerservice.entity.Ticket;
import com.alpha.customerservice.service.Customerservice;

import jakarta.validation.Valid;

@RestController
public class customerController{

	@Autowired
	public Customerservice customerservice;
	
	@PostMapping("/Customer/Createaccount")
	public ResponseEntity<Responsestructure<Customer>> Createaccount(@RequestBody @Valid CustomerDTO customerDTO) {
		
		return customerservice.Createaacount(customerDTO);
	}
	
	@GetMapping("/Customer/Findcustomer")
	public ResponseEntity<Responsestructure<Customer>> Findbyid(@RequestParam long id) {
		
		return customerservice.Findbyid(id);
	}
	
	@DeleteMapping("/Customer/Deletecustomer")
	public ResponseEntity<Responsestructure<Customer>> Deletecustomer(@RequestParam long id) {
		
		return customerservice.Deletecustomer(id);
	}
	
	@GetMapping("/customer/findmoviebyname")
	public MovieDTO findmoviebyname(@RequestParam String title) {
		
		return customerservice.findmoviebyname(title);
	}
	
	@GetMapping("/customer/buytickets")
	public List<TheaterDTO> buytickets(
	        @RequestParam String title,
	        @RequestParam String language,
	        @RequestParam LocalDate date) {

	    return customerservice.buytickets(title, language, date);
	}
	
	@GetMapping("/findseatbyshowidandstatus")
	public List<SeatDTO> findseatbyshowidandstatus(@RequestParam long id,String status) {
		
		return customerservice.findseatbyshowidandstatus(id , status);
	}
	
	
	 @PostMapping("customer/bookseats")
	    public ConformticketconcentDTO bookSeats(@Valid @RequestBody BookseatsDTO bookseatsDTO) {
	        return customerservice.bookseats(bookseatsDTO);
	    }
	 
	 //Retrieve all tickets/bookings of a customer
	 @GetMapping("/customer/ticketpurchase/history")
	 public ResponseEntity<Responsestructure<List<Ticket>>> findbyid(@RequestParam long id) {
		 
		 return customerservice.findbyid(id);
	 }
	 
	 //Find booking/ticket using booking ID
	 @GetMapping("/customer/ticketpurchase/find")
	 public ResponseEntity<Responsestructure<Ticket>> bookingid(@RequestParam long ticketid) {
		 
		 return customerservice.bookingid(ticketid);
	 }
	 
	 //Get upcoming movie bookings
	 @GetMapping("/customer/ticketpurchase/upcoming")
	 public ResponseEntity<Responsestructure<List<Ticket>>> upcomingbookings(@RequestParam long customerid) {
		 
		 return customerservice.upcomingbookings(customerid);
	 }
	 
	 //Check booking status
	 @GetMapping("/customer/ticketpurchase/status")
	 public ResponseEntity<Responsestructure<Ticket>> findingstatusofbooking(@RequestParam long ticketid) {
		 
		 return customerservice.findingstatusofbooking(ticketid);
	 }
	 
	// @GetMapping("/customer/")

	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
