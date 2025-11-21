package com.fiap.futurotrabalho.resources;

import com.fiap.futurotrabalho.domain.Track;
import com.fiap.futurotrabalho.dto.TrackDTO;
import com.fiap.futurotrabalho.services.impl.TrackServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

@SpringBootTest
class TrackResourceTest {

    @InjectMocks
    private TrackResource trackResource;

    @Mock
    private TrackServiceImpl service;

    @Mock
    private ModelMapper mapper;

    private TrackDTO trackDTO;
    private Track track;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        startTrack();
    }

    @Test
    void whenFindAllTrackThenReturnAListOfTracksDTO() {
        when(service.findAllTrack()).thenReturn(List.of(track));
        when(mapper.map(any(), any())).thenReturn(trackDTO);

        ResponseEntity<List<TrackDTO>> response = trackResource.findAllTrack();

        assertNotNull(response);
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ResponseEntity.class, response.getClass());
        assertEquals(ArrayList.class, response.getBody().getClass());
        assertEquals(TrackDTO.class, response.getBody().get(0).getClass());
    }

    @Test
    void whenFindByIdTrackReturnSuccess() {
        when(service.findByIdTrack(anyInt())).thenReturn(track);
        when(mapper.map(any(), any())).thenReturn(trackDTO);

        ResponseEntity<TrackDTO> response = trackResource.findByIdTrack(1);

        assertNotNull(response);
        assertNotNull(response.getBody());
        assertEquals(ResponseEntity.class, response.getClass());
        assertEquals(TrackDTO.class, response.getBody().getClass());
    }

    @Test
    void whenCreateTrackThenReturnCreated() {
        when(service.createTrack(any())).thenReturn(track);

        ResponseEntity<TrackDTO> response = trackResource.createTrack(trackDTO);

        assertNotNull(response.getHeaders().getLocation());
        assertEquals(ResponseEntity.class, response.getClass());
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    void whenUpdateTrackThenReturnSuccess() {
        when(service.updateTrack(trackDTO)).thenReturn(track);
        when(mapper.map(any(), any())).thenReturn(trackDTO);

        ResponseEntity<TrackDTO> response = trackResource.updateTrack(1, trackDTO);

        assertNotNull(response);
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ResponseEntity.class, response.getClass());
        assertEquals(TrackDTO.class, response.getBody().getClass());
    }

    @Test
    void whenDeleteThenReturnSuccess() {
        doNothing().when(service).deleteTrack(anyInt());

        ResponseEntity<Void> response = trackResource.delete(1);

        assertNotNull(response);
        assertEquals(ResponseEntity.class, response.getClass());
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service, times(1)).deleteTrack(anyInt());

    }

    private void startTrack() {
        track = new Track(1, "Curso HTML", "Curso sobre HTML", 3);
        trackDTO = new TrackDTO(1, "Curso HTML", "Curso sobre HTML", 3);
    }
}