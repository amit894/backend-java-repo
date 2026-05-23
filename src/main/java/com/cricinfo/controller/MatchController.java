package com.cricinfo.controller;

import com.cricinfo.domain.enums.MatchStatus;
import com.cricinfo.dto.InningsResponse;
import com.cricinfo.dto.MatchRequest;
import com.cricinfo.dto.MatchSummaryResponse;
import com.cricinfo.service.MatchService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/matches")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    public List<MatchSummaryResponse> getMatches(
            @RequestParam(required = false) MatchStatus status,
            @RequestParam(required = false, defaultValue = "false") boolean live) {
        if (live) {
            return matchService.findLive();
        }
        if (status != null) {
            return matchService.findByStatus(status);
        }
        return matchService.findAll();
    }

    @GetMapping("/{id}")
    public MatchSummaryResponse getMatch(@PathVariable Long id) {
        return matchService.findById(id);
    }

    @GetMapping("/{id}/scorecard")
    public List<InningsResponse> getScorecard(@PathVariable Long id) {
        return matchService.getScorecard(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatchSummaryResponse createMatch(@Valid @RequestBody MatchRequest request) {
        return matchService.create(request);
    }

    @PatchMapping("/{id}/status")
    public MatchSummaryResponse updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        MatchStatus status = MatchStatus.valueOf(body.get("status"));
        String result = body.get("resultSummary");
        return matchService.updateStatus(id, status, result);
    }
}
