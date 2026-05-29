package org.example.hackathon.model.dto.request;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.example.hackathon.model.entity.StatusType;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@Builder
public class PatientDTORequest {
    @NotBlank(message = "Không được để trống tên bệnh nhân")
    private String fullName;
    @NotBlank(message = "Không được để trống bệnh lý/chẩn đoán")
    private String disease;
    @NotNull(message = "Không được để trống chi phí điều trị dự kiến")
    @Min(value = 0,message = "Không được để số âm")
    private Double treatmentFee;
    @NotNull(message = "Không được để trống trạng thái bệnh nhân")
    private StatusType status;
    @NotNull(message = "Không được để trống trạng thái xóa")
    private Boolean isDelete;
}

