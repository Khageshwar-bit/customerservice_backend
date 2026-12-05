package com.alpha.customerservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


//@JsonIgnoreProperties on wrapper too:	Protects against any future extra fields in the envelope
//MovieResponseWrapper:	Unwraps stastuscode/message/data envelope to get the actual MovieDTO
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieResponseWrapper {
    private int stastuscode;
    private String message;
    private MovieDTO data;
	public MovieResponseWrapper(int stastuscode, String message, MovieDTO data) {
		super();
		this.stastuscode = stastuscode;
		this.message = message;
		this.data = data;
	}
	public MovieResponseWrapper() {
		super();
	}
	public int getStastuscode() {
		return stastuscode;
	}
	public void setStastuscode(int stastuscode) {
		this.stastuscode = stastuscode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public MovieDTO getData() {
		return data;
	}
	public void setData(MovieDTO data) {
		this.data = data;
	}
    
   
}
