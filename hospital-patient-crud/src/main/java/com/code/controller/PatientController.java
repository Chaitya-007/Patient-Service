package com.code.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.code.entity.Patient;
import com.code.exception.ResourceNotFoundException;
//import com.code.repository.ProductRepository;
import com.code.service.PatientService;

//import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/papi")
public class PatientController {

	@Autowired
	PatientService patientService;

//	@GetMapping("/patients")
//	public List<Patient> getAllPatients() {
//		return patientService.getAllPatients();
//	}

//	@GetMapping("/patients")
//	public List<Patient> getPatients(@RequestParam(required = false) String name,
//			@RequestParam(required = false) Integer age) {
//		if (name != null && age != null) {
//			return patientService.getPatientsByNameAndAge(name, age);
//		} else {
//			return patientService.getAllPatients();
//		}
//	}
	
	@GetMapping("/patients")
	public List<Patient> getPatients(
	    @RequestParam(name = "name", required = false) String name,
	    @RequestParam(name = "age", required = false) Integer age
	) {
	    if (name != null && age != null) {
	        return patientService.getPatientsByNameAndAge(name, age);
	    } else {
	        return patientService.getAllPatients();
	    }
	}

	@GetMapping("/patients/{id}")
	public Patient getPatientById(@PathVariable("id") int id) throws ResourceNotFoundException {
		return patientService.getPatientById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Patient not found for this id :: " + id));
	}

	@PostMapping("/patients")
	public Patient saveOrder(@RequestBody Patient patient) {
		return patientService.savePatient(patient);
	}

	@PutMapping("/patients/{id}")
	public ResponseEntity<Patient> updatePatient(@PathVariable("id") int id, @RequestBody Patient patientDetails)
			throws ResourceNotFoundException {
		Patient patient = patientService.getPatientById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Patient not found for this id :: " + id));

		patient.setFullName(patientDetails.getFullName());
		patient.setEmail(patientDetails.getEmail());
		patient.setPhone(patientDetails.getPhone());
		patient.setDob(patientDetails.getDob());

		Patient updatedPatient = patientService.savePatient(patient);
		return ResponseEntity.ok(updatedPatient);
	}

	@DeleteMapping("/patients/{id}")
	public ResponseEntity<String> deletePatient(@PathVariable("id") int id) throws ResourceNotFoundException {
		Patient patient = patientService.getPatientById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Patient not found for this id :: " + id));

		patientService.deletePatient(id);
		return ResponseEntity.ok("Patient deleted successfully with id :: " + id);
	}

	@PatchMapping("/patients/{id}")
	public ResponseEntity<Patient> patchPatient(@PathVariable("id") int id, @RequestBody Patient patientDetails)
			throws ResourceNotFoundException {
		Patient patient = patientService.getPatientById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Patient not found for this id :: " + id));

		if (patientDetails.getFullName() != null) {
			patient.setFullName(patientDetails.getFullName());
		}
		if (patientDetails.getEmail() != null) {
			patient.setEmail(patientDetails.getEmail());
		}
		if (patientDetails.getPhone() != null) {
			patient.setPhone(patientDetails.getPhone());
		}
		if (patientDetails.getDob() != null) {
			patient.setDob(patientDetails.getDob());
		}

		Patient updatedPatient = patientService.savePatient(patient);
		return ResponseEntity.ok(updatedPatient);
	}

//	@GetMapping("/patients")
//	public List<Patient> getPatientByFilter(@RequestParam("name") String name, @RequestParam("page") int page) {
//		// Your logic here
////		List<Patient> patients = patientService.getPatientsByName(name);
////		if(patients.isEmpty()) return null;
//		
//		System.out.println("Name : " + name);
//		System.out.println("Patient Age : " + page);
//		
//		return null;
//	}

}
