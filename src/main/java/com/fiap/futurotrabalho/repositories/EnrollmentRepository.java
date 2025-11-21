package com.fiap.futurotrabalho.repositories;

import com.fiap.futurotrabalho.domain.Enrollment;
import com.fiap.futurotrabalho.domain.User;
import com.fiap.futurotrabalho.domain.Track;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {

    Optional<Enrollment> findByUserAndTrack(User user, Track track);

    List<Enrollment> findByUser(User user);

    List<Enrollment> findByTrack(Track track);
}