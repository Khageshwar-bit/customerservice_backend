package com.alpha.customerservice.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class BookseatsDTO {


    @Positive(message = "Customer ID must be greater than zero")
    private long customerId;

    @Positive(message = "Show ID must be greater than zero")
    private long showId;

    @NotNull(message = "Seat numbers cannot be null")
    @NotEmpty(message = "Select at least one seat")
    @Size(max = 10, message = "You cannot select more than 10 seats")
    private List<@NotBlank(message = "Seat number cannot be blank") String> seatno;
    
    
	public BookseatsDTO(long customerId, long showId, List<String> seatno) {
		super();
		this.customerId = customerId;
		this.showId = showId;
		this.seatno = seatno;
	}
	public BookseatsDTO() {
		super();
	}
	public long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}
	public long getShowId() {
		return showId;
	}
	public void setShowId(long showId) {
		this.showId = showId;
	}
	public List<String> getSeatno() {
		return seatno;
	}
	public void setSeatno(List<String> seatno) {
		this.seatno = seatno;
	}

    
}
