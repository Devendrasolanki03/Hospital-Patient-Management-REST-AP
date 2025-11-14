package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Patient;
import com.example.demo.Service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

	@Autowired
	private PatientService service;

	// POST - Add new patient
	@PostMapping
	public ResponseEntity<String> addPatient(@RequestBody Patient patient) {
		service.addPatient(patient);
		return new ResponseEntity<>("Patient added successfully!", HttpStatus.CREATED);
	}

	// GET - All patients
	@GetMapping
	public ResponseEntity<List<Patient>> getAllPatients() {
		List<Patient> list = service.getAllPatients();
		if (list.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// GET - Patient by ID
	@GetMapping("/{id}")
	public ResponseEntity<Patient> getPatientById(@PathVariable int id) {
		Patient patient = service.getPatientById(id);
		if (patient != null) {
			return new ResponseEntity<>(patient, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	// PUT - Update patient details by ID
	@PutMapping("/{id}")
	public ResponseEntity<String> updatePatient(@PathVariable int id, @RequestBody Patient patient) {
		boolean updated = service.updatePatient(id, patient);
		if (updated) {
			return new ResponseEntity<>("Patient updated successfully!", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Patient not found!", HttpStatus.NOT_FOUND);
		}
	}

	// DELETE - Delete patient by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletePatientById(@PathVariable int id) {
		boolean removed = service.deletePatientById(id);
		if (removed) {
			return new ResponseEntity<>("Patient deleted successfully!", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Patient not found!", HttpStatus.NOT_FOUND);
		}
	}

	// DELETE - Delete all patients having a specific disease
	@DeleteMapping("/disease/{disease}")
	public ResponseEntity<String> deletePatientsByDisease(@PathVariable String disease) {
		boolean removed = service.deletePatientsByDisease(disease);
		if (removed) {
			return new ResponseEntity<>("All patients with disease '" + disease + "' deleted!", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("No patients found with disease '" + disease + "'", HttpStatus.NOT_FOUND);
		}
	}

	// GET - Patients by Disease
	@GetMapping("/disease/{disease}")
	public ResponseEntity<List<Patient>> getPatientsByDisease(@PathVariable String disease) {
		List<Patient> list = service.getPatientsByDisease(disease);
		if (list.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// GET - Highest Bill
	@GetMapping("/highest-bill")
	public ResponseEntity<Patient> getHighestBillPatient() {
		Patient patient = service.getHighestBillPatient();
		if (patient != null) {
			return new ResponseEntity<>(patient, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	// GET - Average Bill
	@GetMapping("/average-bill")
	public ResponseEntity<Double> getAverageBill() {
		double avg = service.getAverageBill();
		if (avg > 0) {
			return new ResponseEntity<>(avg, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	// GET - Total Count
	@GetMapping("/count")
	public ResponseEntity<Integer> getTotalPatients() {
		int count = service.getTotalPatients();
		return new ResponseEntity<>(count, HttpStatus.OK);
	}

	// GET - Patients older than a given age
	@GetMapping("/age-above/{age}")
	public ResponseEntity<List<Patient>> getPatientsAboveAge(@PathVariable int age) {
		List<Patient> list = service.getPatientsAboveAge(age);
		if (list.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
}
