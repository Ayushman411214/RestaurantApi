package com.bytebattler.Restaurant.Controllers.SignIn;

import com.bytebattler.Restaurant.Models.UserModel;
import com.bytebattler.Restaurant.Security.CustomUserDetailsService;
import com.bytebattler.Restaurant.Services.UserService;
import com.bytebattler.Restaurant.Utility.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SignIn {
	@Autowired
	private JwtUtils jwtUtils;
	@Autowired
	private UserService userService;
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	@Autowired
	private AuthenticationManager authenticationManager;

	@PostMapping("/signin")
	ResponseEntity<String> signup(@RequestBody UserModel user) {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
			UserDetails _user = customUserDetailsService.loadUserByUsername(user.getUserName());
			String jwt = jwtUtils.generateToken(_user.getUsername());
			return new ResponseEntity<>(jwt, HttpStatus.ACCEPTED);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
		}
	}
}
