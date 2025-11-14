package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Patient;

import java.util.*;

@Service
public class PatientService {

    private List<Patient> patientList = new ArrayList<>();

    // Add new patient
    public void addPatient(Patient patient) {
        patientList.add(patient);
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return patientList;
    }

    // Get patient by ID
    public Patient getPatientById(int id) {
        return patientList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Update patient by ID
    public boolean updatePatient(int id, Patient updatedPatient) {
        for (int i = 0; i < patientList.size(); i++) {
            if (patientList.get(i).getId() == id) {
                patientList.set(i, updatedPatient);
                return true;
            }
        }
        return false;
    }

    // Delete patient by ID
    public boolean deletePatientById(int id) {
        return patientList.removeIf(p -> p.getId() == id);
    }

    // Delete all patients by disease
    public boolean deletePatientsByDisease(String disease) {
        return patientList.removeIf(p -> p.getDisease().equalsIgnoreCase(disease));
    }

    // Get patients by disease
    public List<Patient> getPatientsByDisease(String disease) {
        List<Patient> result = new ArrayList<>();
        for (Patient p : patientList) {
            if (p.getDisease().equalsIgnoreCase(disease)) {
                result.add(p);
            }
        }
        return result;
    }

    // Get patient with highest bill
    public Patient getHighestBillPatient() {
        return patientList.stream()
                .max(Comparator.comparingDouble(Patient::getBillAmount))
                .orElse(null);
    }

    // Get average bill amount
    public double getAverageBill() {
        if (patientList.isEmpty()) return 0.0;
        double total = 0;
        for (Patient p : patientList) {
            total += p.getBillAmount();
        }
        return total / patientList.size();
    }

    // Get total count
    public int getTotalPatients() {
        return patientList.size();
    }

    // Get all patients older than given age
    public List<Patient> getPatientsAboveAge(int age) {
        List<Patient> result = new ArrayList<>();
        for (Patient p : patientList) {
            if (p.getAge() > age) {
                result.add(p);
            }
        }
        return result;
    }
}

