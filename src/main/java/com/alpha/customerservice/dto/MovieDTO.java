package com.alpha.customerservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


//@JsonIgnoreProperties on MovieDTO: Ignores shows and any other extra fields inside the movie object
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieDTO {

    
    private long id;

    private String title;

    private String description;

    private String cast;

    private double duration;

    private String language;

    public MovieDTO() {

    }

	public MovieDTO(long id, String title, String description, String cast, double duration, String language) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.cast = cast;
		this.duration = duration;
		this.language = language;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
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

	public String getCast() {
		return cast;
	}

	public void setCast(String cast) {
		this.cast = cast;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}
    
    
}