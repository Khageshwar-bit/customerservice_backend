package com.alpha.customerservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TheaterDTO {

	 private long id;

	    private String name;
	    
	    private long contact;

	    private String description;

	    private String city;

	    private String mailid;

	    private int totalscreens;

	    private String status;
	    
	    private String address;

		public TheaterDTO(long id, String name, long contact, String description, String city, String mailid,
				int totalscreens, String status, String address) {
			super();
			this.id = id;
			this.name = name;
			this.contact = contact;
			this.description = description;
			this.city = city;
			this.mailid = mailid;
			this.totalscreens = totalscreens;
			this.status = status;
			this.address = address;
		}

		public TheaterDTO() {
			super();
		}

		public long getId() {
			return id;
		}

		public void setId(long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public long getContact() {
			return contact;
		}

		public void setContact(long contact) {
			this.contact = contact;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public String getMailid() {
			return mailid;
		}

		public void setMailid(String mailid) {
			this.mailid = mailid;
		}

		public int getTotalscreens() {
			return totalscreens;
		}

		public void setTotalscreens(int totalscreens) {
			this.totalscreens = totalscreens;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}
	    
	    
}
