package com.cricinfo.controller;

import com.cricinfo.domain.enums.MatchFormat;
import com.cricinfo.dto.SeriesRequest;
import com.cricinfo.dto.SeriesResponse;
import com.cricinfo.service.SeriesService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/series")
public class SeriesController {

    private final SeriesService seriesService;

    public SeriesController(SeriesService seriesService) {
        this.seriesService = seriesService;
    }

    @GetMapping
    public List<SeriesResponse> getSeries(@RequestParam(required = false) MatchFormat format) {
        if (format != null) {
            return seriesService.findByFormat(format);
        }
        return seriesService.findAll();
    }

    @GetMapping("/{id}")
    public SeriesResponse getSeriesById(@PathVariable Long id) {
        return seriesService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SeriesResponse createSeries(@Valid @RequestBody SeriesRequest request) {
        return seriesService.create(request);
    }
}
