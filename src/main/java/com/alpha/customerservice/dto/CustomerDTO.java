package com.alpha.customerservice.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class CustomerDTO {

    @NotBlank(message = "Customer name cannot be empty")
    private String name;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Enter a valid email address")
    private String mail;

    @Positive(message = "Phone number must be positive")
    @Min(value = 1000000000L, message = "Phone number must contain 10 digits")
    @Max(value = 9999999999L, message = "Phone number must contain 10 digits")
    private long phoneno;

    @Min(value = 10, message = "Age must be at least 10")
    @Max(value = 80, message = "Age cannot exceed 80")
    private int age;

    @NotBlank(message = "Gender cannot be empty")
    private String gender;
	
	public CustomerDTO() {
		super();
	}
	public CustomerDTO(String name, String mail, long phoneno, int age, String gender) {
		super();
		this.name = name;
		this.mail = mail;
		this.phoneno = phoneno;
		this.age = age;
		this.gender = gender;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public long getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(long phoneno) {
		this.phoneno = phoneno;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
}
