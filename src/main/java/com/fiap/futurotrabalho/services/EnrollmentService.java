package com.fiap.futurotrabalho.services;

import com.fiap.futurotrabalho.domain.Enrollment;
import com.fiap.futurotrabalho.dto.EnrollmentCreateDTO;
import java.util.List;

public interface EnrollmentService {

    Enrollment enroll(EnrollmentCreateDTO dto);

    Enrollment findById(Integer id);

    List<Enrollment> findByUser(Integer userId);

    Enrollment updateProgress(Integer id, Integer progress);

    void cancel(Integer id);
}