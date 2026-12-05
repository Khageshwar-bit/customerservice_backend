package com.alpha.customerservice.service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.alpha.customerservice.dto.BookseatsDTO;
import com.alpha.customerservice.dto.ConformticketconcentDTO;
import com.alpha.customerservice.dto.CustomerDTO;
import com.alpha.customerservice.dto.MovieDTO;
import com.alpha.customerservice.dto.MovieResponseWrapper;
import com.alpha.customerservice.dto.Responsestructure;
import com.alpha.customerservice.dto.SeatDTO;
import com.alpha.customerservice.dto.SeatResponseWrapper;
import com.alpha.customerservice.dto.ShowDTO;
import com.alpha.customerservice.dto.ShowResponseWrapper;
import com.alpha.customerservice.dto.TheaterDTO;
import com.alpha.customerservice.dto.TheaterResponseWrapper;
import com.alpha.customerservice.entity.Customer;
import com.alpha.customerservice.entity.Ticket;
import com.alpha.customerservice.exception.CustomerAlreadyExistwithphonenoException;
import com.alpha.customerservice.exception.CustomerNotFoundException;
import com.alpha.customerservice.exception.MovieNotFoundException;
import com.alpha.customerservice.exception.SeatsNotFoundException;
import com.alpha.customerservice.repository.Customerrepository;
import com.alpha.customerservice.repository.Ticketrepository;


@Service
public class Customerservice {

	@Autowired
	public Customerrepository customerrepository;
	
	@Autowired
	public Ticketrepository ticketrepository;
	
	
	public ResponseEntity<Responsestructure<Customer>> Createaacount(CustomerDTO customerDTO) {
		
      Optional<Customer> cutomeroptional = customerrepository.findByPhoneno(customerDTO.getPhoneno());
		
		if(cutomeroptional.isPresent()) {
			throw new CustomerAlreadyExistwithphonenoException();
		}
		Customer customer = new Customer();
		 customer.setName(customerDTO.getName());
		 customer.setAge(customerDTO.getAge());
		 customer.setPhoneno(customerDTO.getPhoneno());
		 customer.setMail(customerDTO.getMail());
		 customer.setGender(customerDTO.getGender());
		Customer accountcreated =customerrepository.save(customer);
		Responsestructure<Customer> rs = new Responsestructure<Customer>();
		rs.setStastuscode(HttpStatus.CREATED.value());
		rs.setData(accountcreated);
		rs.setMessage("THEATER IS CREATED ");
		return new ResponseEntity<Responsestructure<Customer>>(rs,HttpStatus.CREATED);
	}


	public ResponseEntity<Responsestructure<Customer>> Findbyid(long id) {
		   Customer customer = customerrepository.findById(id).orElseThrow(() -> new CustomerNotFoundException());
		   Responsestructure<Customer> rs = new Responsestructure<>();
		        rs.setStastuscode(HttpStatus.FOUND.value());
	            rs.setMessage("CUSTOMER FOUND");
	            rs.setData(customer);

	            return new ResponseEntity<Responsestructure<Customer>>(rs, HttpStatus.FOUND);
	  
	}


	public ResponseEntity<Responsestructure<Customer>> Deletecustomer(long id) {
		
		   Customer customer = customerrepository.findById(id).orElseThrow(() -> new CustomerNotFoundException());
		   customerrepository.delete(customer);
		   Responsestructure<Customer> rs = new Responsestructure<>();
		        rs.setStastuscode(HttpStatus.FOUND.value());
	            rs.setMessage("CUSTOMER FOUND");
	            rs.setData(customer);

	            return new ResponseEntity<Responsestructure<Customer>>(rs, HttpStatus.FOUND);
		
	}

	@Autowired
	public RestTemplate restTemplate;


    public MovieDTO findmoviebyname(String title) {

        String url = "http://localhost:8080/customerfindmovie?title=" + title;

        try {
  
          MovieResponseWrapper response = restTemplate.getForObject(url, MovieResponseWrapper.class);

            if (response == null || response.getData() == null) {
                throw new MovieNotFoundException();
            }
                MovieDTO movie = response.getData();
                return movie;

        }
        catch (HttpClientErrorException.NotFound e1) {
            throw new MovieNotFoundException();
        }
        catch (ResourceAccessException e) {
            throw new RuntimeException("Movie Service is not available");
        }
    }

    
    
	public List<TheaterDTO> buytickets(String title, String language, LocalDate date) {
		
		String url = "http://localhost:8080/customer/buytickets?title={title}&language={language}&date={date}";

	        try {

	            TheaterResponseWrapper response = restTemplate.getForObject( url, 
			                          TheaterResponseWrapper.class, title,language, date );

	            if (response == null || response.getData() == null
	                    || response.getData().isEmpty()) {

	                throw new MovieNotFoundException();
	            }
	                return response.getData();
	        } 
	        catch (HttpClientErrorException.NotFound e) {
	            throw new MovieNotFoundException();
	        }
	        catch (ResourceAccessException e) {
	            throw new RuntimeException("Theater Service is not available");
	        }
	}
	
	
	
	


	public List<SeatDTO> findseatbyshowidandstatus(long id, String status) {

		String url = "http://localhost:8080/findseatbyshowidandstatus?id={id}&status={status}";
		
		try {
			SeatResponseWrapper response = restTemplate.getForObject(url, 
					                                SeatResponseWrapper.class,id,status);
	       
			if (response.getData().isEmpty()) {
                throw new MovieNotFoundException();
            }

            return response.getData();

        } 
		catch (HttpClientErrorException.NotFound e) {
            throw new SeatsNotFoundException();
            } 
		catch (ResourceAccessException e) {
            throw new RuntimeException("Theater Service is not available");
        }
}
	
	
	
	@Autowired
	private RedisTemplate<String, Object> redisTemplate;
	
	
	
	
	public ConformticketconcentDTO bookseats(BookseatsDTO bookseatsDTO) {

	    Customer customer = customerrepository.findById(bookseatsDTO.getCustomerId())
	            .orElseThrow(() -> new RuntimeException("Customer not found"));

	    String url = "http://localhost:8080/customer/seatsreserved";

	//    restTemplate.postForEntity(url, bookseatsDTO, String.class);
	    
	    ResponseEntity<Responsestructure<List<SeatDTO>>> seatresponse =
	            restTemplate.exchange(
	                    url,
	                    HttpMethod.POST,
	                    new HttpEntity<>(bookseatsDTO),
	                    new ParameterizedTypeReference<Responsestructure<List<SeatDTO>>>() {}
	            );

	    List<SeatDTO> reservedSeats = seatresponse.getBody().getData();
	    
	    
	    for (SeatDTO seat : reservedSeats) {

	        System.out.println("Seat Number: " + seat.getSeatno());

	        System.out.println("Category: " + seat.getCategory());
	    }
	    
	    
	    ResponseEntity<Responsestructure<ShowDTO>> response =
	    	    restTemplate.exchange(
	    	        "http://localhost:8080/theater/findshow/findbyid?id={id}",
	    	        HttpMethod.GET,
	    	        null,
	    	        new ParameterizedTypeReference<Responsestructure<ShowDTO>>() {},
	    	        bookseatsDTO.getShowId()
	    	    );
	    
	    if (response.getBody() == null ||
	            response.getBody().getData() == null) {
	        throw new RuntimeException("Show details not found");
	    }

	    ShowDTO show = response.getBody().getData();
	    System.out.println("Movie Name: " + show.getMovie().getTitle());

	    System.out.println("Theater Name: " + show.getTheater().getName());

	    BigDecimal ticketPrice = BigDecimal.ZERO;
	    BigDecimal convenienceFee = BigDecimal.ZERO;

	    for (SeatDTO seat : reservedSeats) {

	        ticketPrice = ticketPrice.add(BigDecimal.valueOf(250));

	        switch (seat.getCategory().toUpperCase()) {

	            case "SILVER":
	                convenienceFee = convenienceFee.add(BigDecimal.valueOf(10));
	                break;

	            case "GOLD":
	                convenienceFee = convenienceFee.add(BigDecimal.valueOf(20));
	                break;

	            case "PLATINUM":
	                convenienceFee = convenienceFee.add(BigDecimal.valueOf(25));
	                break;

	            default:
	                throw new RuntimeException(
	                        "Invalid seat category: " + seat.getCategory());
	        }
	    }

	    BigDecimal totalAmount = ticketPrice.add(convenienceFee);

//	    This takes every SeatDTO and extracts its seat number.
	    List<String> seatNumbers = new ArrayList<>();

	    for (SeatDTO seat : reservedSeats) {
	        seatNumbers.add(seat.getSeatno());
	    }
	    
//       Extracts the category from each seat.
//	     Removes duplicate categories.
//	     Combines the categories into one String separated by commas.
	    List<String> categories = new ArrayList<>();

	    for (SeatDTO seat : reservedSeats) {

	        String seatCategory = seat.getCategory();

	        if (!categories.contains(seatCategory)) {
	            categories.add(seatCategory);
	        }
	    }

	    String category = String.join(", ", categories);

	    ConformticketconcentDTO confirmation =
	            new ConformticketconcentDTO();

	    confirmation.setMoviename(show.getTitle());
	    confirmation.setDate(show.getDate());
	    confirmation.setTime(show.getTime());
	    confirmation.setLanguage(show.getLanguage());
	    confirmation.setSeatno(seatNumbers);
	    confirmation.setCategory(category);
	    confirmation.setSeats(reservedSeats.size());
	    confirmation.setTheatername(show.getTheater().getName());
	    confirmation.setScreenno(show.getScreenno());
	    confirmation.setTicketprice(ticketPrice);
	    confirmation.setConviniencefee(convenienceFee);
	    confirmation.setTotalamout(totalAmount);
	    confirmation.setCustomername(customer.getName());
	    confirmation.setCustomerno(customer.getPhoneno());
	    
	    System.out.println(confirmation.getTotalamout());
	    
	   // String key = "booking:" + bookseatsDTO.getCustomerId();
	    
	    String bookingId = UUID.randomUUID().toString();

	    String key = "booking:" + bookseatsDTO.getCustomerId()
	            + ":" + bookingId;	

	    confirmation.setBookingid(bookingId);

	    redisTemplate.opsForValue().set(
	            key,
	            confirmation,
	            Duration.ofMinutes(2)
	    );
	    
	    return confirmation;
	    
	    
	}


	public ResponseEntity<Responsestructure<List<Ticket>>> findbyid(long id) {

	    Customer customer = customerrepository.findById(id)
	            .orElseThrow(() -> new RuntimeException());

	    List<Ticket> tk = ticketrepository.findByCustomer(customer);

	    Responsestructure<List<Ticket>> rs = new Responsestructure<>();

	    rs.setStastuscode(HttpStatus.OK.value());
	    rs.setMessage("FETCHED SUCCESSFULL");
	    rs.setData(tk);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}


	public ResponseEntity<Responsestructure<Ticket>> bookingid(long ticketid) {

		Ticket tk = ticketrepository.findById(ticketid).orElseThrow(() -> new RuntimeException());
		Responsestructure<Ticket> rs = new Responsestructure<Ticket>();
		rs.setData(tk);
		rs.setStastuscode(HttpStatus.OK.value());
		rs.setMessage(null);
		return new ResponseEntity<Responsestructure<Ticket>>(rs , HttpStatus.OK);
	}


	public ResponseEntity<Responsestructure<List<Ticket>>> upcomingbookings(long customerid) {
		
		Customer customer =customerrepository.findById(customerid).orElseThrow(() -> new RuntimeException());
		
		List<Ticket> ticket =ticketrepository.findByCustomerAndDateGreaterThanEqual(customer ,LocalDate.now());
		Responsestructure<List<Ticket>> rs = new Responsestructure<List<Ticket>>();
		rs.setData(ticket);
		rs.setStastuscode(HttpStatus.OK.value());
		rs.setMessage("Found Upcoming bookings");
		return new ResponseEntity<Responsestructure<List<Ticket>>>(rs , HttpStatus.OK);
	}


	public ResponseEntity<Responsestructure<Ticket>> findingstatusofbooking(long ticketid) {
		
		Ticket ticket =ticketrepository.findById(ticketid).orElseThrow(() -> new RuntimeException());
	    
		Responsestructure<Ticket> rs = new Responsestructure<Ticket>();
		rs.setData(ticket);
		rs.setStastuscode(HttpStatus.OK.value());
		rs.setMessage(null);
		return new ResponseEntity<Responsestructure<Ticket>>(rs , HttpStatus.OK);
	}
	
	
	
	
	
	
}



	
	
	

