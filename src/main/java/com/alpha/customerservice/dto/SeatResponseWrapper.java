package com.alpha.customerservice.dto;

import java.util.List;


public class SeatResponseWrapper {

	 private int stastuscode;
	    private String message;
	    private List<SeatDTO> data;
		public SeatResponseWrapper(int stastuscode, String message, List<SeatDTO> data) {
			super();
			this.stastuscode = stastuscode;
			this.message = message;
			this.data = data;
		}
		public SeatResponseWrapper() {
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
		public List<SeatDTO> getData() {
			return data;
		}
		public void setData(List<SeatDTO> data) {
			this.data = data;
		}
	    
	   
}
