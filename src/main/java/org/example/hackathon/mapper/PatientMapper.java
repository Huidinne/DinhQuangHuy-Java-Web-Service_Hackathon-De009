package org.example.hackathon.mapper;

import org.example.hackathon.model.dto.request.PatientDTORequest;
import org.example.hackathon.model.dto.response.PatientDTOResponse;
import org.example.hackathon.model.entity.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {
    public Patient dtoToPatient(PatientDTORequest patientDTORequest){
        return Patient.builder()
                .fullName(patientDTORequest.getFullName())
                .disease(patientDTORequest.getDisease())
                .treatmentFee(patientDTORequest.getTreatmentFee())
                .status(patientDTORequest.getStatus())
                .isDelete(patientDTORequest.getIsDelete())
                .build();
    }

    public PatientDTOResponse ormToPatientResponse(Patient patient){
        return PatientDTOResponse.builder()
                .id(patient.getId())
                .fullName(patient.getFullName())
                .disease(patient.getDisease())
                .treatmentFee(patient.getTreatmentFee())
                .status(patient.getStatus())
                .isDelete(patient.getIsDelete())
                .build();
    }
}

