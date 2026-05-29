package org.example.hackathon.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.hackathon.exception.PatientNotFound;
import org.example.hackathon.mapper.PatientMapper;
import org.example.hackathon.model.dto.request.PatientDTORequest;
import org.example.hackathon.model.dto.response.PatientDTOResponse;
import org.example.hackathon.model.entity.Patient;
import org.example.hackathon.repository.PatientRepository;
import org.example.hackathon.service.PatientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public List<PatientDTOResponse> getPatients() {
        List<Patient> list = patientRepository.findAll();
        return list.stream().map(patientMapper::ormToPatientResponse).toList();
    }

    @Override
    public Page<PatientDTOResponse> getAllPatients(Integer page, Integer pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Patient> pageResult = patientRepository.findAll(pageable);
        List<Patient> content = pageResult.getContent();
        List<PatientDTOResponse> contentResult = content.stream().map(patientMapper::ormToPatientResponse).toList();
        return new PageImpl<>(
            contentResult, pageResult.getPageable(),pageResult.getTotalElements()
        );
    }

    @Override
    public PatientDTOResponse insertPatient(PatientDTORequest patientDTORequest) {
        Patient patient = patientMapper.dtoToPatient(patientDTORequest);
        Patient result = patientRepository.save(patient);
        return patientMapper.ormToPatientResponse(result);
    }

    @Override
    public PatientDTOResponse updatePatient(Long id, PatientDTORequest patientDTORequest) {
        patientRepository.findById(id).orElseThrow(()-> new PatientNotFound("Không tìm thấy bệnh nhân có mã: "+id));
        Patient patient = patientMapper.dtoToPatient(patientDTORequest);
        patient.setId(id);
        Patient result = patientRepository.save(patient);
        return patientMapper.ormToPatientResponse(result);
    }

    @Override
    public PatientDTOResponse updatePartialPatient(Long id, PatientDTORequest patientDTORequest) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new PatientNotFound("Không tìm thấy bệnh nhân có mã: " + id));
        if (patientDTORequest.getIsDelete() != null) {
            patient.setIsDelete(patientDTORequest.getIsDelete());
        }
        if (patientDTORequest.getFullName() != null && !patientDTORequest.getFullName().isBlank()) {
            patient.setFullName(patientDTORequest.getFullName());
        }
        if(patientDTORequest.getStatus()!=null && !patientDTORequest.getStatus().toString().isBlank()){
            patient.setStatus(patientDTORequest.getStatus());
        }
        if(patientDTORequest.getDisease()!=null && !patientDTORequest.getDisease().isBlank()){
            patient.setDisease(patientDTORequest.getDisease());
        }
        if(patientDTORequest.getTreatmentFee()!=null && patientDTORequest.getTreatmentFee()>0){
            patient.setTreatmentFee(patientDTORequest.getTreatmentFee());
        }
        Patient result = patientRepository.save(patient);
        return patientMapper.ormToPatientResponse(result);
    }

    @Override
    public PatientDTOResponse deletePatient(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new PatientNotFound("Không tìm thấy thuốc có mã: " + id));
        patient.setIsDelete(false);
        Patient result = patientRepository.save(patient);
        return patientMapper.ormToPatientResponse(result);
    }
}

