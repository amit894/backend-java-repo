package com.cricinfo.service;

import com.cricinfo.domain.entity.Series;
import com.cricinfo.domain.enums.MatchFormat;
import com.cricinfo.dto.SeriesRequest;
import com.cricinfo.dto.SeriesResponse;
import com.cricinfo.exception.ResourceNotFoundException;
import com.cricinfo.mapper.CricketMapper;
import com.cricinfo.repository.SeriesRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SeriesService {

    private final SeriesRepository seriesRepository;
    private final CricketMapper mapper;

    public SeriesService(SeriesRepository seriesRepository, CricketMapper mapper) {
        this.seriesRepository = seriesRepository;
        this.mapper = mapper;
    }

    public SeriesResponse create(SeriesRequest request) {
        Series series = new Series(
                request.name(), request.format(), request.startDate(), request.endDate());
        return mapper.toSeriesResponse(seriesRepository.save(series));
    }

    @Transactional(readOnly = true)
    public List<SeriesResponse> findAll() {
        return seriesRepository.findAll().stream().map(mapper::toSeriesResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<SeriesResponse> findByFormat(MatchFormat format) {
        return seriesRepository.findByFormat(format).stream()
                .map(mapper::toSeriesResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SeriesResponse findById(Long id) {
        return mapper.toSeriesResponse(getSeries(id));
    }

    public Series getSeries(Long id) {
        return seriesRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Series not found: " + id));
    }
}
