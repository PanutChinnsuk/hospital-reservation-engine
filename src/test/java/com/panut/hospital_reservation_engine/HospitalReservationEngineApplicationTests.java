package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.api.data.authentication.AuthenticationData;
import com.panut.hospital_reservation_engine.application.backend.authentication.impl.AuthenticationServiceImpl;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;


class HospitalReservationEngineApplicationTests implements IntegrationDevTest {
	@Autowired
	private AuthenticationServiceImpl authenticationService;

	@Test
	void contextLoads() {
	}



	@Test
	@Transactional
	void testAuth() {
		MockHttpServletRequest request = new MockHttpServletRequest();

		request.setRemoteAddr("127.0.0.1");
		request.setMethod("POST");
		request.setRequestURI("/api/login");

		request.addHeader("Authorization", "Bearer test-token");
		request.addParameter("username", "testuser");

		request.setAttribute("userId", 123L);

		AuthenticationData data = new AuthenticationData();
		data.setPassword("admin");
		data.setUsername("admin");

		Map<String,String> expected = authenticationService
				.authenticate(data, "2.1.2.5.2522");

		Assertions.assertNotNull(expected);

	}

}
