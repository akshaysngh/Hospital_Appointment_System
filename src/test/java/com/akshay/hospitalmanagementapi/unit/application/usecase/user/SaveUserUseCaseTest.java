package com.akshay.hospitalmanagementapi.unit.application.usecase.user;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.akshay.hospitalmanagementapi.HospitalManagementApiApplication;
import com.akshay.hospitalmanagementapi.application.usecase.user.SaveUserUseCase;
import com.akshay.hospitalmanagementapi.domain.dtos.auth.UserDTO;
import com.akshay.hospitalmanagementapi.domain.entities.auth.User;
import com.akshay.hospitalmanagementapi.domain.repositories.auth.UserRepository;

/**
 * 
 * @author akshay singh
 * @version 1.0
 */
@SpringBootTest(classes = HospitalManagementApiApplication.class)
@TestInstance(Lifecycle.PER_CLASS)
@ActiveProfiles("test")
public class SaveUserUseCaseTest {

	@Autowired
	private SaveUserUseCase saveUser;

	@Autowired
	private UserRepository userRepository;

	@AfterAll
	public void terminate() {
		userRepository.deleteAll();
	}

	/**
	 * Should execute findUserByLogin method successfully
	 * 
	 */
	@Test
	@DisplayName("Should execute save method")
	public void testSaveUser() throws Exception {

		User user = new User(new UserDTO("testSavedUser", "password"));

		user = (User) saveUser.execute(user);

		assertNotNull(user.getId());
	}
}
