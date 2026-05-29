package org.example.hackathon.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hackathon.model.dto.request.PatientDTORequest;
import org.example.hackathon.model.dto.response.ApiDataResponse;
import org.example.hackathon.model.dto.response.PatientDTOResponse;
import org.example.hackathon.service.PatientService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<PatientDTOResponse>>> getPatients() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách bệnh nhân thành công",
                patientService.getPatients(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/pagination")
    public ResponseEntity<ApiDataResponse<Page<PatientDTOResponse>>> getPatientPaging(@RequestParam(name = "page", defaultValue = "1") Integer page) {
        Integer pageSize = 5;
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách bệnh nhân trang " + page + " thành công",
                patientService.getAllPatients(page - 1, pageSize),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<PatientDTOResponse>> insertPatient(@Valid @RequestBody PatientDTORequest patientDTORequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm mới bệnh nhân thành công",
                patientService.insertPatient(patientDTORequest),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<PatientDTOResponse>> updatePatient(@PathVariable Long id, @Valid @RequestBody PatientDTORequest patientDTORequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật thông tin bệnh nhân thành công",
                patientService.updatePatient(id, patientDTORequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<PatientDTOResponse>> updatePartialPatient(@PathVariable Long id, @RequestBody PatientDTORequest patientDTORequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật thông tin bệnh nhân thành công",
                patientService.updatePartialPatient(id, patientDTORequest),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<PatientDTOResponse>> deleteMedication(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật thông tin bệnh nhân thành công",
                patientService.deletePatient(id),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}

