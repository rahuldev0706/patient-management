package com.pm.patient_service.mapper;

import java.time.LocalDate;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.model.Patient;

public class PatientMapper {
	public static PatientResponseDTO toDTO(Patient patient)
	{
		PatientResponseDTO patientDTO=new PatientResponseDTO();
		patientDTO.setId(patient.getId().toString());
		patientDTO.setAddress(patient.getAddress());
		patientDTO.setDateOfBirth(patient.getDateOfBirth().toString());
		patientDTO.setEmail(patient.getEmail());
		patientDTO.setName(patient.getName());
		
		
		
		return patientDTO;
	}
	
	public static Patient toModel(PatientRequestDTO patientRequestDTO)
	{
		Patient patient=new Patient();
		patient.setAddress(patientRequestDTO.getAddress());
		patient.setEmail(patientRequestDTO.getEmail());
		patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
		patient.setName(patientRequestDTO.getName());
		patient.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
		
		
		return patient;
	}
}
