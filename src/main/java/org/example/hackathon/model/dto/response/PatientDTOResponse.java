package org.example.hackathon.model.dto.response;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.hackathon.model.entity.StatusType;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PatientDTOResponse {
    private Long id;
    private String fullName;
    private String disease;
    private Double treatmentFee;
    private StatusType status;
    private Boolean isDelete;
}
