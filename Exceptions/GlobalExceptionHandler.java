package com.pup.taguig.Exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.pup.taguig.DTO.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 400 - Bean Validation failed, one message for each field
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponseDTO> handleValidation(MethodArgumentNotValidException ex) {

		Map<String, String> errors = new HashMap<String, String>();

		for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
			if (!errors.containsKey(fieldError.getField())) {
				errors.put(fieldError.getField(), fieldError.getDefaultMessage());
			}
		}

		return buildResponse(HttpStatus.BAD_REQUEST, "Validation failed", errors);
	}

	// 400 - a rule we check in the service (example: author does not exist)
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorResponseDTO> handleBadRequest(BadRequestException ex) {

		Map<String, String> errors = new HashMap<String, String>();
		errors.put(ex.getField(), ex.getMessage());

		return buildResponse(HttpStatus.BAD_REQUEST, "Validation failed", errors);
	}

	// 400 - the JSON is broken or a value has the wrong type
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponseDTO> handleBadJson(HttpMessageNotReadableException ex) {

		return buildResponse(HttpStatus.BAD_REQUEST, "Request body is missing or not valid JSON", new HashMap<String, String>());
	}

	// 400 - example: /api/users/abc or ?page=abc
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ErrorResponseDTO> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {

		Map<String, String> errors = new HashMap<String, String>();
		errors.put(ex.getName(), "Invalid value");

		return buildResponse(HttpStatus.BAD_REQUEST, "Invalid request parameter", errors);
	}

	// 404
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleNotFound(NotFoundException ex) {

		return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), new HashMap<String, String>());
	}

	// 409 - duplicate email
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ErrorResponseDTO> handleConflict(ConflictException ex) {

		Map<String, String> errors = new HashMap<String, String>();
		errors.put(ex.getField(), ex.getMessage());

		return buildResponse(HttpStatus.CONFLICT, ex.getMessage(), errors);
	}

	// 409 - the database unique key stopped a duplicate (two requests at the same time)
	@ExceptionHandler(DuplicateKeyException.class)
	public ResponseEntity<ErrorResponseDTO> handleDuplicateKey(DuplicateKeyException ex) {

		Map<String, String> errors = new HashMap<String, String>();
		errors.put("email", "Email already exists");

		return buildResponse(HttpStatus.CONFLICT, "Email already exists", errors);
	}

	private ResponseEntity<ErrorResponseDTO> buildResponse(HttpStatus status, String message, Map<String, String> errors) {

		ErrorResponseDTO response = new ErrorResponseDTO();

		response.setStatus(status.value());
		response.setMessage(message);
		response.setErrors(errors);

		return ResponseEntity.status(status).body(response);
	}

}
