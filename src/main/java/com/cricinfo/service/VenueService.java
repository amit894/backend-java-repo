package com.cricinfo.service;

import com.cricinfo.domain.entity.Venue;
import com.cricinfo.dto.VenueRequest;
import com.cricinfo.dto.VenueResponse;
import com.cricinfo.exception.ResourceNotFoundException;
import com.cricinfo.mapper.CricketMapper;
import com.cricinfo.repository.VenueRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VenueService {

    private final VenueRepository venueRepository;
    private final CricketMapper mapper;

    public VenueService(VenueRepository venueRepository, CricketMapper mapper) {
        this.venueRepository = venueRepository;
        this.mapper = mapper;
    }

    public VenueResponse create(VenueRequest request) {
        Venue venue = new Venue(request.name(), request.city(), request.country(), request.capacity());
        return mapper.toVenueResponse(venueRepository.save(venue));
    }

    @Transactional(readOnly = true)
    public List<VenueResponse> findAll() {
        return venueRepository.findAll().stream().map(mapper::toVenueResponse).toList();
    }

    @Transactional(readOnly = true)
    public VenueResponse findById(Long id) {
        return mapper.toVenueResponse(getVenue(id));
    }

    public Venue getVenue(Long id) {
        return venueRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found: " + id));
    }
}
