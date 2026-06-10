package com.example.dto;

public class UserDto {
	
	private int id;
    private String name;
    private String email;
    private String role;
    
	public UserDto(int i, String name, String email, String role) {
		super();
		this.id = i;
		this.name = name;
		this.email = email;
		this.role = role;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}	

	public String getEmail() {
		return email;
	}

	public String getRole() {
		return role;
	}
	
}
