package com.fiap.futurotrabalho.services;

import com.fiap.futurotrabalho.domain.Track;
import com.fiap.futurotrabalho.dto.TrackDTO;

import java.util.List;

public interface TrackService {

    List<Track> findAllTrack();
    Track findByIdTrack(Integer id);
    Track createTrack(TrackDTO track);
    Track updateTrack(TrackDTO track);
    void deleteTrack(Integer id);
}
