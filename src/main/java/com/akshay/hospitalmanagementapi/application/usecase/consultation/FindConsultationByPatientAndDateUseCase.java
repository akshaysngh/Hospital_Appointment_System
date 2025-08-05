package com.akshay.hospitalmanagementapi.application.usecase.consultation;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.akshay.hospitalmanagementapi.domain.entities.Consultation;
import com.akshay.hospitalmanagementapi.domain.repositories.ConsultationRepository;

/**
 * This class is used to execute the findConsultationByPatientAndDate method
 * from consultation repository
 * 
 * @author akshay singh
 * @version 1.0
 */
@Component
public class FindConsultationByPatientAndDateUseCase {

	@Autowired
	private ConsultationRepository consultationRepository;

	/**
	 * Executes the findConsultationByPatientAndDate method from Consultation
	 * repository
	 * 
	 * @param patientId        The patient's id from the consultation
	 * @param consultationDate The date of the consultation
	 * @return The corresponding consultation if successful, or null if it is
	 *         non-existent
	 *
	 */
	public Consultation execute(Long patientId, LocalDateTime consultationDate) {
		return this.consultationRepository.findConsultationByPatientAndDate(patientId, consultationDate);
	}
}
