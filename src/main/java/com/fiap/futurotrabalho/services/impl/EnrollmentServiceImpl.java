package com.fiap.futurotrabalho.services.impl;

import com.fiap.futurotrabalho.domain.*;
import com.fiap.futurotrabalho.dto.EnrollmentCreateDTO;
import com.fiap.futurotrabalho.exceptions.DataIntegratyViolationException;
import com.fiap.futurotrabalho.exceptions.ObjectNotFoundException;
import com.fiap.futurotrabalho.repositories.EnrollmentRepository;
import com.fiap.futurotrabalho.repositories.TrackRepository;
import com.fiap.futurotrabalho.repositories.UserRepository;
import com.fiap.futurotrabalho.services.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final TrackRepository trackRepository;
    private final ModelMapper mapper;

    @Override
    public Enrollment enroll(EnrollmentCreateDTO dto) {
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new ObjectNotFoundException("Usuário não encontrado"));
        Track track = trackRepository.findById(dto.getTrackId()).orElseThrow(() -> new ObjectNotFoundException("Trilha não encontrada"));
        enrollmentRepository.findByUserAndTrack(user, track).ifPresent(e -> {
            throw new DataIntegratyViolationException("Usuário já matriculado nesta trilha.");
        });
        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setTrack(track);
        enrollment.setStatus(EnrollmentStatus.ENROLLED);
        enrollment.setProgress(0);
        enrollment.setEnrolledAt(LocalDateTime.now());
        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment findById(Integer id) {
        return enrollmentRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Matrícula não encontrada"));
    }

    @Override
    public List<Enrollment> findByUser(Integer userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ObjectNotFoundException("Usuário não encontrado"));
        return enrollmentRepository.findByUser(user);
    }

    @Override
    public Enrollment updateProgress(Integer id, Integer progress) {
        Enrollment enrollment = findById(id);
        if (progress < 0 || progress > 100) {
            throw new DataIntegratyViolationException("Progresso deve ser entre 0 e 100.");
        }
        enrollment.setProgress(progress);
        if (progress == 100) {
            enrollment.setStatus(EnrollmentStatus.COMPLETED);
            enrollment.setCompletedAt(LocalDateTime.now());
        } else if (progress > 0) {
            enrollment.setStatus(EnrollmentStatus.IN_PROGRESS);
        }
        return enrollmentRepository.save(enrollment);
    }

    @Override
    public void cancel(Integer id) {
        Enrollment enrollment = findById(id);
        enrollment.setStatus(EnrollmentStatus.CANCELED);
        enrollmentRepository.save(enrollment);
    }
}
