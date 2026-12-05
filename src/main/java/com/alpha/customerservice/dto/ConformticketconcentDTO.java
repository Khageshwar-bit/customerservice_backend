package com.alpha.customerservice.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ConformticketconcentDTO {

	private String moviename;
	private LocalDate date;
	private LocalTime time;
	private String language;
	private List<String> seatno;
	private String category;
	private int seats;
	private String theatername; 
	private int screenno;
	private BigDecimal ticketprice;
	private BigDecimal conviniencefee;
	private BigDecimal totalamount; 
	private String customername; 
	private long customerno;
	private String bookingid;
	public ConformticketconcentDTO(String moviename, LocalDate date, LocalTime time, String language, List<String> seatno,
			String category, int seats, String theatername, int screenno, BigDecimal ticketprice, BigDecimal conviniencefee,
			BigDecimal totalamout, String customername, long customerno, String bookingid) {
		super();
		this.moviename = moviename;
		this.date = date;
		this.time = time;
		this.language = language;
		this.seatno = seatno;
		this.category = category;
		this.seats = seats;
		this.theatername = theatername;
		this.screenno = screenno;
		this.ticketprice = ticketprice;
		this.conviniencefee = conviniencefee;
		this.totalamount = totalamout;
		this.customername = customername;
		this.customerno = customerno;
		this.bookingid=bookingid;
	}
	public ConformticketconcentDTO() {
		super();
	}
	public String getMoviename() {
		return moviename;
	}
	public void setMoviename(String moviename) {
		this.moviename = moviename;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public LocalTime getTime() {
		return time;
	}
	public void setTime(LocalTime time) {
		this.time = time;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public List<String> getSeatno() {
		return seatno;
	}
	public void setSeatno(List<String> seatno) {
		this.seatno = seatno;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getSeats() {
		return seats;
	}
	public void setSeats(int seats) {
		this.seats = seats;
	}
	public String getTheatername() {
		return theatername;
	}
	public void setTheatername(String theatername) {
		this.theatername = theatername;
	}
	public int getScreenno() {
		return screenno;
	}
	public void setScreenno(int screenno) {
		this.screenno = screenno;
	}
	public BigDecimal getTicketprice() {
		return ticketprice;
	}
	public void setTicketprice(BigDecimal ticketprice) {
		this.ticketprice = ticketprice;
	}
	public BigDecimal getConviniencefee() {
		return conviniencefee;
	}
	public void setConviniencefee(BigDecimal conviniencefee) {
		this.conviniencefee = conviniencefee;
	}
	public BigDecimal getTotalamout() {
		return totalamount;
	}
	public void setTotalamout(BigDecimal totalamout) {
		this.totalamount = totalamout;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public long getCustomerno() {
		return customerno;
	}
	public void setCustomerno(long customerno) {
		this.customerno = customerno;
	}
	public String getBookingid() {
		return bookingid;
	}
	public void setBookingid(String bookingid) {
		this.bookingid = bookingid;
	}
	
	
}
