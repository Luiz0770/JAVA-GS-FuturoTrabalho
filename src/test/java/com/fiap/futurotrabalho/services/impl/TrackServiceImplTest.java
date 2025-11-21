package com.fiap.futurotrabalho.services.impl;

import com.fiap.futurotrabalho.domain.Track;
import com.fiap.futurotrabalho.dto.TrackDTO;
import com.fiap.futurotrabalho.exceptions.DataIntegratyViolationException;
import com.fiap.futurotrabalho.exceptions.ObjectNotFoundException;
import com.fiap.futurotrabalho.repositories.TrackRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

@SpringBootTest
class TrackServiceImplTest {

    @InjectMocks
    private TrackServiceImpl service;

    @Mock
    private TrackRepository trackRepository;

    @Mock
    private ModelMapper mapper;

    private Track track;
    private TrackDTO trackDTO;
    private Optional<Track> optionalTrack;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        startTrack();
    }

    @Test
    void whenFindByIdTrackThenReturnTrackInstance() {
        when(trackRepository.findById(anyInt())).thenReturn(optionalTrack);

        Track response = service.findByIdTrack(1);

        assertNotNull(response);
        assertEquals(Track.class, response.getClass());
    }

    @Test
    void whenFindByIdTrackThenReturnAnObjectNotFound() {
        when(trackRepository.findById(anyInt())).thenThrow(new ObjectNotFoundException("Object não encontrado"));

        try {
            service.findByIdTrack(1);
        }
        catch (Exception ex) {
            assertEquals(ObjectNotFoundException.class, ex.getClass());
            assertEquals("Object não encontrado", ex.getMessage());
        }
    }

    @Test
    void whenFindAllThenReturnAnListOfTrack() {
        when(trackRepository.findAll()).thenReturn(List.of(track));

        List<Track> response = service.findAllTrack();
        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals(Track.class, response.get(0).getClass());
    }

    @Test
    void whenCreateTrackThenReturnSuccess() {
        when(trackRepository.save(any())).thenReturn(track);

        Track response = service.createTrack(trackDTO);

        assertNotNull(response);
        assertEquals(Track.class, response.getClass());
    }

    @Test
    void whenCreateTrackThenReturnAnDataIntegrityViolationException() {
        when(trackRepository.findByTitle(anyString())).thenReturn(optionalTrack);

        try {
            optionalTrack.get().setId(2);
            service.createTrack(trackDTO);
        }
        catch (Exception ex) {
            assertEquals(DataIntegratyViolationException.class, ex.getClass());
            assertEquals("Titulo já cadastrado no sistema", ex.getMessage());
        }
    }

    @Test
    void whenUpdateTrackThenReturnSuccess() {
        when(trackRepository.save(any())).thenReturn(track);

        Track response = service.updateTrack(trackDTO);

        assertNotNull(response);
        assertEquals(Track.class, response.getClass());
    }

    @Test
    void whenUpdateTrackThenReturnAnDataIntegrityViolationException() {
        when(trackRepository.findByTitle(anyString())).thenReturn(optionalTrack);

        try {
            optionalTrack.get().setId(2);
            service.createTrack(trackDTO);
        }
        catch (Exception ex) {
            assertEquals(DataIntegratyViolationException.class, ex.getClass());
            assertEquals("Titulo já cadastrado no sistema", ex.getMessage());
        }
    }

    @Test
    void deleteTrackWithSuccess() {
        when(trackRepository.findById(anyInt())).thenReturn(optionalTrack);
        doNothing().when(trackRepository).deleteById(anyInt());
        service.deleteTrack(1);
        verify(trackRepository, times(1)).deleteById(anyInt());
    }

    @Test
    void deleteTrackWithObjectNotFoundException() {
        when(trackRepository.findById(anyInt())).thenThrow(new ObjectNotFoundException("Object não encontrado"));

        try {
            service.deleteTrack(1);
        }
        catch (Exception ex) {
            assertEquals(ObjectNotFoundException.class, ex.getClass());
            assertEquals("Object não encontrado", ex.getMessage());
        }
    }

    private void startTrack() {
        track = new Track(1, "Curso HTML", "Curso sobre HTML", 3);
        trackDTO = new TrackDTO(1, "Curso HTML", "Curso sobre HTML", 3);
        optionalTrack = Optional.of(new Track(1, "Curso HTML", "Curso sobre HTML", 3));
    }
}