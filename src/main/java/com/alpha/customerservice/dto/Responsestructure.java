package com.alpha.customerservice.dto;


public class Responsestructure<T> {
	
	private int stastuscode;
	private String message;
	private T data;
	public Responsestructure() {
		super();
	}
	public Responsestructure(int stastuscode, String message, T data) {
		super();
		this.stastuscode = stastuscode;
		this.message = message;
		this.data = data;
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
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	
	

}