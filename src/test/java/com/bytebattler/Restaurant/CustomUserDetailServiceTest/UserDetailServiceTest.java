package com.bytebattler.Restaurant.CustomUserDetailServiceTest;

import com.bytebattler.Restaurant.Security.CustomUserDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Slf4j
@SpringBootTest
public class UserDetailServiceTest {
	@Autowired
	CustomUserDetailsService customUserDetailsService;


	@ParameterizedTest
	@CsvSource({
			"Ayushman"
	})
	void loadUserByUsernameTest(String name) {
		UserDetails user = customUserDetailsService.loadUserByUsername(name);
		log.info("@@@@ The user is " + String.valueOf(user));
		assertEquals("Ayushman", user.getUsername());
	}


}
