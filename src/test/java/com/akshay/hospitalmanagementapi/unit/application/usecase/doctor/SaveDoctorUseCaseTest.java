package com.akshay.hospitalmanagementapi.unit.application.usecase.doctor;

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
import com.akshay.hospitalmanagementapi.application.usecase.doctor.SaveDoctorUseCase;
import com.akshay.hospitalmanagementapi.domain.dtos.AddressDTO;
import com.akshay.hospitalmanagementapi.domain.dtos.doctor.DoctorDTO;
import com.akshay.hospitalmanagementapi.domain.entities.Doctor;
import com.akshay.hospitalmanagementapi.domain.enums.Specialty;
import com.akshay.hospitalmanagementapi.domain.repositories.DoctorRepository;

/**
 * 
 * @author akshay singh
 * @version 1.0
 */
@SpringBootTest(classes = HospitalManagementApiApplication.class)
@TestInstance(Lifecycle.PER_CLASS)
@ActiveProfiles("test")
public class SaveDoctorUseCaseTest {

	@Autowired
	private SaveDoctorUseCase saveDoctor;

	@Autowired
	private DoctorRepository doctorRepository;

	@AfterAll
	public void terminate() {
		doctorRepository.deleteAll();
	}

	/**
	 * Should execute save method successfully
	 * 
	 */
	@Test
	@DisplayName("Should execute save method")
	public void testSaveDoctor() throws Exception {
		DoctorDTO doctorDTO = new DoctorDTO("test", "test@gmail.com", "123456", "99999999", Specialty.ORTHOPEDICS,
				new AddressDTO("TEST STREET", "NEIGHBORHOOD", "12345678", "CITY", "ST", null, null));

		Doctor doctor = new Doctor(doctorDTO);

		doctor = saveDoctor.execute(doctor);

		assertNotNull(doctor.getId());
	}
}
