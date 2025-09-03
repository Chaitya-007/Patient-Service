package com.code.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.entity.Patient;

import com.code.repository.PatientRepository;

@Service
public class PatientService {

	@Autowired
	PatientRepository patientRepo;

	public List<Patient> getAllPatients() {
		return patientRepo.findAll();
	}

	public Optional<Patient> getPatientById(int id) {
		return patientRepo.findById((long) id);
	}

	public Patient savePatient(Patient patient) {
		return patientRepo.save(patient);
	}

	public void deletePatient(int id) {
		patientRepo.deleteById((long) id);
	}

//	public List<Patient> getPatientsByNameAndAge(String name, int age) {
//		int currentYear = java.time.LocalDate.now().getYear();
//		int targetYear = currentYear - age;
//		return patientRepo.findByNameAndDobYear(name, targetYear);
//	}

	// for finding patients of exact age
//	public List<Patient> getPatientsByNameAndExactAge(String name, int age) {
//	    LocalDate today = java.time.LocalDate.now();
//	    LocalDate dob = today.minusYears(age);
//	    return patientRepo.findByFullNameAndDob(name, dob);
//	}

	// for finding patients currently having give age
	public List<Patient> getPatientsByNameAndAge(String name, int age) {
		LocalDate today = java.time.LocalDate.now();
		LocalDate dobFrom = today.minusYears(age + 1).plusDays(1);
		LocalDate dobTo = today.minusYears(age);
		return patientRepo.findByFullNameAndDobBetween(name, dobFrom, dobTo);
	}
}
