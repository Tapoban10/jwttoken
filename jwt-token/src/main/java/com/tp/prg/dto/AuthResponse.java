package com.tp.prg.dto;

import lombok.AllArgsConstructor;


public class AuthResponse {
	private String token;
	
	
	
	public AuthResponse(String token) {
		super();
		this.token = token;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	@Override
	public String toString() {
		return "AuthResponse [token=" + token + "]";
	}
	
	
}
