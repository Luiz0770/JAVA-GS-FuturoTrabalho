package com.fiap.futurotrabalho.resources;

import com.fiap.futurotrabalho.domain.Enrollment;
import com.fiap.futurotrabalho.dto.EnrollmentCreateDTO;
import com.fiap.futurotrabalho.dto.EnrollmentDTO;
import com.fiap.futurotrabalho.services.EnrollmentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/enrollments")
public class EnrollmentResource {

    @Autowired
    private EnrollmentService service;

    @Autowired
    private ModelMapper mapper;

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> findById(@PathVariable Integer id) {
        Enrollment enrollment = service.findById(id);
        return ResponseEntity.ok(mapper.map(enrollment, EnrollmentDTO.class));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<EnrollmentDTO>> listByUser(@PathVariable Integer userId) {
        List<EnrollmentDTO> list = service.findByUser(userId).stream()
                .map(e -> mapper.map(e, EnrollmentDTO.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<EnrollmentDTO> enroll(@RequestBody EnrollmentCreateDTO dto) {
        Enrollment enrollment = service.enroll(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(enrollment.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PatchMapping("/{id}/progress")
    public ResponseEntity<EnrollmentDTO> updateProgress(@PathVariable Integer id, @RequestParam Integer progress) {
        Enrollment enrollment = service.updateProgress(id, progress);
        return ResponseEntity.ok(mapper.map(enrollment, EnrollmentDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Integer id) {
        service.cancel(id);
        return ResponseEntity.noContent().build();
    }
}
