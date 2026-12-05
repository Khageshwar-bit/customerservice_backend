package com.alpha.customerservice.dto;

import java.util.List;

public class ShowResponseWrapper {

	 private int stastuscode;
	    private String message;
	    private List<ShowDTO> data;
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
		public List<ShowDTO> getData() {
			return data;
		}
		public void setData(List<ShowDTO> data) {
			this.data = data;
		}
		public ShowResponseWrapper() {
			super();
		}
		public ShowResponseWrapper(int stastuscode, String message, List<ShowDTO> data) {
			super();
			this.stastuscode = stastuscode;
			this.message = message;
			this.data = data;
		}
		
	    
}
