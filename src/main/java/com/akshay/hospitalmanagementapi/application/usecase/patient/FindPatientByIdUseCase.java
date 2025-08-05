package com.akshay.hospitalmanagementapi.application.usecase.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.akshay.hospitalmanagementapi.domain.entities.Patient;
import com.akshay.hospitalmanagementapi.domain.repositories.PatientRepository;

/**
 * This class is used to execute the findById method
 * 
 * @author akshay singh
 * @version 1.0
 */
@Component
public class FindPatientByIdUseCase {

	@Autowired
	private PatientRepository patientRepository;

	/**
	 * Executes the findById method from Patient repository
	 * 
	 * @param id A long representing the patient's unique identifier
	 * 
	 * @return The corresponding patient if successful, or null if it is
	 *         non-existent
	 *
	 */
	public Patient execute(Long id) {
		return patientRepository.findById(id).orElse(null);
	}
}
