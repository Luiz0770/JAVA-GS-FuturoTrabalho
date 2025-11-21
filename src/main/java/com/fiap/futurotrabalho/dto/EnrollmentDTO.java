package com.fiap.futurotrabalho.dto;


import com.fiap.futurotrabalho.domain.EnrollmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentDTO {

    private Integer id;
    private Integer userId;
    private Integer trackId;
    private EnrollmentStatus status;
    private Integer progress;
    private LocalDateTime enrolledAt;
    private LocalDateTime completedAt;
}