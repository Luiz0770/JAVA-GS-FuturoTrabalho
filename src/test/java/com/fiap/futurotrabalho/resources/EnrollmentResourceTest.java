package com.fiap.futurotrabalho.resources;

import com.fiap.futurotrabalho.domain.Enrollment;
import com.fiap.futurotrabalho.domain.EnrollmentStatus;
import com.fiap.futurotrabalho.dto.EnrollmentCreateDTO;
import com.fiap.futurotrabalho.dto.EnrollmentDTO;
import com.fiap.futurotrabalho.services.EnrollmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class EnrollmentResourceTest {

    @InjectMocks
    private EnrollmentResource resource;

    @Mock
    private EnrollmentService service;

    @Mock
    private ModelMapper mapper;

    private Enrollment enrollment;
    private EnrollmentDTO enrollmentDTO;
    private EnrollmentCreateDTO createDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        startEnrollmentObjects();
    }

    // ---------------------------------------------
    // POST /enrollments - enroll
    // ---------------------------------------------
    @Test
    void whenEnrollThenReturnCreated() {
        when(service.enroll(any())).thenReturn(enrollment);

        ResponseEntity<EnrollmentDTO> response = resource.enroll(createDTO);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getHeaders().getLocation());
    }

    // ---------------------------------------------
    // GET /enrollments/{id}
    // ---------------------------------------------
    @Test
    void whenFindByIdReturnSuccess() {
        when(service.findById(anyInt())).thenReturn(enrollment);
        when(mapper.map(any(), any())).thenReturn(enrollmentDTO);

        ResponseEntity<EnrollmentDTO> response = resource.findById(1);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(EnrollmentDTO.class, response.getBody().getClass());
    }

    // ---------------------------------------------
    // GET /enrollments/users/{userId}
    // ---------------------------------------------
    @Test
    void whenListByUserReturnListOfDTOs() {
        when(service.findByUser(anyInt())).thenReturn(List.of(enrollment));
        when(mapper.map(any(), any())).thenReturn(enrollmentDTO);

        ResponseEntity<List<EnrollmentDTO>> response = resource.listByUser(1);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ArrayList.class, response.getBody().getClass());
        assertEquals(EnrollmentDTO.class, response.getBody().get(0).getClass());
    }

    // ---------------------------------------------
    // PATCH /enrollments/{id}/progress
    // ---------------------------------------------
    @Test
    void whenUpdateProgressReturnSuccess() {
        when(service.updateProgress(anyInt(), anyInt())).thenReturn(enrollment);
        when(mapper.map(any(), any())).thenReturn(enrollmentDTO);

        ResponseEntity<EnrollmentDTO> response = resource.updateProgress(1, 60);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(EnrollmentDTO.class, response.getBody().getClass());
    }

    // ---------------------------------------------
    // DELETE /enrollments/{id}
    // ---------------------------------------------
    @Test
    void whenCancelThenReturnNoContent() {
        doNothing().when(service).cancel(anyInt());

        ResponseEntity<Void> response = resource.cancel(1);

        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service, times(1)).cancel(anyInt());
    }

    // ---------------------------------------------
    // Mock objects
    // ---------------------------------------------
    private void startEnrollmentObjects() {
        enrollment = new Enrollment(1, null, null, EnrollmentStatus.ENROLLED, 0, LocalDateTime.now(),null);
        enrollmentDTO = new EnrollmentDTO(1, 1, 1, EnrollmentStatus.ENROLLED, 0, LocalDateTime.now(), null);
        createDTO = new EnrollmentCreateDTO();
        createDTO.setUserId(1);
        createDTO.setTrackId(1);
    }
}