package com.fiap.futurotrabalho.resources;

import com.fiap.futurotrabalho.dto.TrackDTO;
import com.fiap.futurotrabalho.services.TrackService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/tracks")
public class TrackResource {

    @Autowired
    private TrackService service;

    @Autowired
    private ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<TrackDTO>> findAllTrack() {
        List<TrackDTO> tracksDTO = service.findAllTrack().stream().map(track -> mapper.map(track, TrackDTO.class)).collect(Collectors.toList());
        return ResponseEntity.ok().body(tracksDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackDTO> findByIdTrack(@PathVariable Integer id) {
        return ResponseEntity.ok().body(mapper.map(service.findByIdTrack(id), TrackDTO.class));
    }

    @PostMapping
    public ResponseEntity<TrackDTO> createTrack(@RequestBody TrackDTO track) {
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(service.createTrack(track).getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrackDTO> updateTrack(@PathVariable Integer id, @RequestBody TrackDTO track) {
        track.setId(id);
        return ResponseEntity.ok().body(mapper.map(service.updateTrack(track), TrackDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteTrack(id);
        return ResponseEntity.noContent().build();
    }

}
