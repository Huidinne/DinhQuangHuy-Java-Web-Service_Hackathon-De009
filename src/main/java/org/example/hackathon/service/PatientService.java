package org.example.hackathon.service;


import org.example.hackathon.model.dto.request.PatientDTORequest;
import org.example.hackathon.model.dto.response.PatientDTOResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PatientService {
    List<PatientDTOResponse> getPatients();
    Page<PatientDTOResponse> getAllPatients(Integer page, Integer pageSize);
    PatientDTOResponse insertPatient(PatientDTORequest patientDTORequest);
    PatientDTOResponse updatePatient(Long id, PatientDTORequest patientDTORequest);
    PatientDTOResponse updatePartialPatient(Long id, PatientDTORequest patientDTORequest);
    PatientDTOResponse deletePatient(Long id);
}

