package com.hibernate.dto;

public class StudentDto {
	
	private Integer id;
	private String name;
	private String email;
	private String contactNo;
	
	public StudentDto() {
	}
	
	public StudentDto(String name, String email,  String contactNo) {
		super();
		this.name = name;
		this.email = email;
		this.contactNo = contactNo;
	}

	public StudentDto(Integer id, String name, String email, String contactNo) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.contactNo = contactNo;
	}
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	@Override
	public String toString() {
		return "StudentDto [id=" + id + ", name=" + name + ", email=" + email + ", contactNo=" + contactNo + "]";
		
		
	}

}
