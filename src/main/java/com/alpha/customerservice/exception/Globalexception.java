package com.alpha.customerservice.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.alpha.customerservice.dto.Responsestructure;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;


@RestControllerAdvice
public class Globalexception {

	@ExceptionHandler(CustomerAlreadyExistwithphonenoException.class)
	public ResponseEntity<Responsestructure<String>> HandleCustomerAlreadyExistwithphoneno() {
		
		Responsestructure<String> rs = new Responsestructure<String>();
		rs.setStastuscode(HttpStatus.CONFLICT.value());
		rs.setData("CREATE A NEW ACCOUNT");
		rs.setMessage("CUSTOMER IS ALREADY REGISTERED");
		
		return new ResponseEntity<Responsestructure<String>>(rs ,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<Responsestructure<String>> HandleCustomerNotFound() {
		
		Responsestructure<String> rs = new Responsestructure<String>();
		rs.setStastuscode(HttpStatus.NOT_FOUND.value());
		rs.setData("NOT FOUND");
		rs.setMessage("CUSTOMER DETAILS NOT FOUND ");
		
		return new ResponseEntity<Responsestructure<String>>(rs ,HttpStatus.NOT_FOUND);
	}
	
//	 // Handle RestTemplate communication errors (calling other microservices)
//    @ExceptionHandler(RestClientException.class)
//    public ResponseEntity<ErrorResponse> handleRestClientException(RestClientException ex) {
//        ErrorResponse error = new ErrorResponse(
//            503,
//            "Service Unavailable",
//            "Failed to communicate with movie service: " + ex.getMessage()
//        );
//        return new ResponseEntity<>(error, HttpStatus.SERVICE_UNAVAILABLE);
//    }

//    // Handle 4xx errors from upstream service (e.g., movie not found)
//    @ExceptionHandler(HttpClientErrorException.class)
//    public ResponseEntity<ErrorResponse> handleHttpClientError(HttpClientErrorException ex) {
//        ErrorResponse error = new ErrorResponse(
//            ex.getStatusCode().value(),
//            "Client Error",
//            "Movie service returned: " + ex.getMessage()
//        );
//        return new ResponseEntity<>(error, ex.getStatusCode());
//    }

//    // Handle 5xx errors from upstream service
//    @ExceptionHandler(HttpServerErrorException.class)
//    public ResponseEntity<ErrorResponse> handleHttpServerError(HttpServerErrorException ex) {
//        ErrorResponse error = new ErrorResponse(
//            502,
//            "Bad Gateway",
//            "Movie service error: " + ex.getMessage()
//        );
//        return new ResponseEntity<>(error, HttpStatus.BAD_GATEWAY);
//    }

    // Handle movie not found (custom exception)
    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<Responsestructure<String>> handleMovieNotFound(MovieNotFoundException ex) {
    	Responsestructure<String> rs = new Responsestructure<String>();
		rs.setStastuscode(HttpStatus.NOT_FOUND.value());
		rs.setData("NOT FOUND");
		rs.setMessage("MOVIE NOT FOUND ");
		
		return new ResponseEntity<Responsestructure<String>>(rs ,HttpStatus.NOT_FOUND);
    }

//    // Catch-all for any other unexpected exceptions
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
//        ErrorResponse error = new ErrorResponse(
//            500,
//            "Internal Server Error",
//            "Something went wrong: " + ex.getMessage()
//        );
//        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
    
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(
            RuntimeException ex) {

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
    
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Responsestructure<HashMap<String, String>> handlemethodargumentnotvalidexception(MethodArgumentNotValidException ex){
    	
    	Responsestructure<HashMap<String, String>> rs = new Responsestructure<HashMap<String,String>>();
    	rs.setStastuscode(HttpStatus.BAD_REQUEST.value());
    	rs.setMessage("DATA VALIDATION FAILED .ERROR COUNT: "+ ex.getErrorCount());
    	
    	HashMap<String, String> hashmap = new HashMap<String, String>();
    	
    	List<ObjectError> oe = ex.getAllErrors();
    	for(ObjectError objectError : oe) {
    		FieldError fieldError = (FieldError)objectError;
    		
    		hashmap.put(fieldError.getField(), objectError.getDefaultMessage());
    	
    	}
    		rs.setData(hashmap);
    		return rs;
    	
    }
	
	
	

}

