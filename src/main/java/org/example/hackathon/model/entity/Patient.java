package org.example.hackathon.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "patients")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100,nullable = false,unique = true)
    private String fullName;
    @Column(length = 100, nullable = false)
    private String disease;
    private Double treatmentFee;
    private StatusType status;
    @Column(name = "is_delete")
    private Boolean isDelete;
}

