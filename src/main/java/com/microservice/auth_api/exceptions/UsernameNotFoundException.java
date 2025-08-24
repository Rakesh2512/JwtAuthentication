package com.microservice.auth_api.exceptions;

public class UsernameNotFoundException extends RuntimeException {

	public UsernameNotFoundException(String message) {
		super(message);
	}
}
