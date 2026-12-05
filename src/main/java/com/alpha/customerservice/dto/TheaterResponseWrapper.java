package com.alpha.customerservice.dto;

import java.util.List;

public class TheaterResponseWrapper {

    private int stastuscode;
    private String message;
    private List<TheaterDTO> data;
	public TheaterResponseWrapper(int stastuscode, String message, List<TheaterDTO> data) {
		super();
		this.stastuscode = stastuscode;
		this.message = message;
		this.data = data;
	}
	public TheaterResponseWrapper() {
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
	public List<TheaterDTO> getData() {
		return data;
	}
	public void setData(List<TheaterDTO> data) {
		this.data = data;
	}

   
}
