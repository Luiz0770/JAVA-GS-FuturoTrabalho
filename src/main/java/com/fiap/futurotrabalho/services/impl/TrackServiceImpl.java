package com.fiap.futurotrabalho.services.impl;

import com.fiap.futurotrabalho.domain.Track;
import com.fiap.futurotrabalho.dto.TrackDTO;
import com.fiap.futurotrabalho.exceptions.DataIntegratyViolationException;
import com.fiap.futurotrabalho.exceptions.ObjectNotFoundException;
import com.fiap.futurotrabalho.repositories.TrackRepository;
import com.fiap.futurotrabalho.services.TrackService;
import lombok.NonNull;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TrackServiceImpl implements TrackService {

    @Autowired
    private TrackRepository trackRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public Track findByIdTrack(Integer id) {
        Optional<Track> obj = trackRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Object não encontrado"));
    }

    public List<Track> findAllTrack() {
        return trackRepository.findAll();
    }

    @Override
    public Track createTrack(TrackDTO track) {
        Track mappedTrack = mapper.map(track, Track.class);
        findByTitle(track);
        return trackRepository.save(mappedTrack);
    }

    @Override
    public Track updateTrack(TrackDTO track) {
        findByTitle(track);
        Track mappedTrack = mapper.map(track, Track.class);
        return trackRepository.save(mappedTrack);
    }

    @Override
    public void deleteTrack(@NonNull Integer id) {
        findByIdTrack(id);
        trackRepository.deleteById(id);
    }

    private void findByTitle(TrackDTO track) {
        Optional<Track> obj = trackRepository.findByTitle(track.getTitle());
        if (obj.isPresent() && !obj.get().getId().equals(track.getId())) {
            throw new DataIntegratyViolationException("Titulo já cadastrado no sistema");
        }
    }
}
