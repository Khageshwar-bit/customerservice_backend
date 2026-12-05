package com.alpha.customerservice.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	private String name;
	private String mail;
	private long phoneno;
	private int age;
	private String gender;
	
	@OneToMany(mappedBy = "customer")
	@JsonManagedReference
	private List<Ticket> clist ;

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

	public List<Ticket> getClist() {
		return clist;
	}

	public void setClist(List<Ticket> clist) {
		this.clist = clist;
	}

	public Customer() {
		super();
	}

	public Customer(String name, String mail, long phoneno, int age, String gender, List<Ticket> clist) {
		super();
		this.name = name;
		this.mail = mail;
		this.phoneno = phoneno;
		this.age = age;
		this.gender = gender;
		this.clist = clist;
	}
}
