package com.LMS.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<RequestResponse<Object>> authenction(AuthenticationException e) {

		ResponseEasy<Object> res = new ResponseEasy<>();

		return new ResponseEntity<>(res.setResponse(HttpStatus.UNAUTHORIZED.value(), e.getMessage(), null),
				HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<RequestResponse<Object>> notFound(ResourceNotFoundException e) {

		ResponseEasy<Object> res = new ResponseEasy<>();

		return new ResponseEntity<>(res.setResponse(HttpStatus.NOT_FOUND.value(), e.getMessage(), null),
				HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<RequestResponse<Object>> accessDenied(AccessDeniedException e) {

		ResponseEasy<Object> res = new ResponseEasy<>();

		return new ResponseEntity<>(res.setResponse(HttpStatus.FORBIDDEN.value(), e.getMessage(), null),
				HttpStatus.FORBIDDEN);
	}

	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<RequestResponse<Object>> badRequest(BadRequestException e) {

		ResponseEasy<Object> res = new ResponseEasy<>();

		return new ResponseEntity<>(res.setResponse(HttpStatus.BAD_REQUEST.value(), e.getMessage(), null),
				HttpStatus.BAD_REQUEST);
	}
}