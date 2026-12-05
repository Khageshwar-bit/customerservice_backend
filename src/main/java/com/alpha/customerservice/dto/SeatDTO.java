package com.alpha.customerservice.dto;



public class SeatDTO {
	
		private long id;
		private String seatno;
		private String category;
		private String status;
		private ShowDTO show;
		public SeatDTO(long id, String seatno, String category, String status, ShowDTO show) {
			super();
			this.id = id;
			this.seatno = seatno;
			this.category = category;
			this.status = status;
			this.show = show;
		}
		public SeatDTO() {
			super();
		}
		public long getId() {
			return id;
		}
		public void setId(long id) {
			this.id = id;
		}
		public String getSeatno() {
			return seatno;
		}
		public void setSeatno(String seatno) {
			this.seatno = seatno;
		}
		public String getCategory() {
			return category;
		}
		public void setCategory(String category) {
			this.category = category;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public ShowDTO getShow() {
			return show;
		}
		public void setShow(ShowDTO show) {
			this.show = show;
		}

		
}
