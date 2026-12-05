package com.alpha.customerservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;


public class ShowDTO {

	 private Long id;

	    private String title;

	    private String description;

	    private LocalDate date;

	    private LocalTime time;

	    private String language;

	    private double duration;

	    private int screenno;
	    
	    private double price;

	    private MovieDTO movie;

	    private TheaterDTO theater;

		public ShowDTO(Long id, String title, String description, LocalDate date, LocalTime time, String language,
				double duration, int screenno, double price, MovieDTO movie, TheaterDTO theater) {
			super();
			this.id = id;
			this.title = title;
			this.description = description;
			this.date = date;
			this.time = time;
			this.language = language;
			this.duration = duration;
			this.screenno = screenno;
			this.price = price;
			this.movie = movie;
			this.theater = theater;
		}

		public ShowDTO() {
			super();
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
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

		public double getDuration() {
			return duration;
		}

		public void setDuration(double duration) {
			this.duration = duration;
		}

		public int getScreenno() {
			return screenno;
		}

		public void setScreenno(int screenno) {
			this.screenno = screenno;
		}

		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
		}

		public MovieDTO getMovie() {
			return movie;
		}

		public void setMovie(MovieDTO movie) {
			this.movie = movie;
		}

		public TheaterDTO getTheater() {
			return theater;
		}

		public void setTheater(TheaterDTO theater) {
			this.theater = theater;
		}
	    
	    
}
