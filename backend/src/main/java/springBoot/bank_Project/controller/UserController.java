package springBoot.bank_Project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import springBoot.bank_Project.model.User;
import springBoot.bank_Project.service.UserSrevice;

@RestController
@CrossOrigin
public class UserController {

	@Autowired
	UserSrevice service;
	
	 @PostMapping("/login")
	    public ResponseEntity<String> login(@RequestBody User user) {
	        try {
	            User a = service.login(user);
	            if (a != null) {
	                return new ResponseEntity<>("found", HttpStatus.OK);
	            } else {
	                return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
	            }
	        } catch (Exception e) {
	            return new ResponseEntity<>("Server error",HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	    }
}
