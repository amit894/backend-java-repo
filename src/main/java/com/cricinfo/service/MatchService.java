package com.cricinfo.service;

import com.cricinfo.domain.entity.Match;
import com.cricinfo.domain.entity.Series;
import com.cricinfo.domain.entity.Team;
import com.cricinfo.domain.entity.Venue;
import com.cricinfo.domain.enums.MatchStatus;
import com.cricinfo.dto.InningsResponse;
import com.cricinfo.dto.MatchRequest;
import com.cricinfo.dto.MatchSummaryResponse;
import com.cricinfo.exception.ResourceNotFoundException;
import com.cricinfo.mapper.CricketMapper;
import com.cricinfo.repository.InningsRepository;
import com.cricinfo.repository.MatchRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MatchService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final TeamService teamService;
    private final SeriesService seriesService;
    private final VenueService venueService;
    private final CricketMapper mapper;

    public MatchService(
            MatchRepository matchRepository,
            InningsRepository inningsRepository,
            TeamService teamService,
            SeriesService seriesService,
            VenueService venueService,
            CricketMapper mapper) {
        this.matchRepository = matchRepository;
        this.inningsRepository = inningsRepository;
        this.teamService = teamService;
        this.seriesService = seriesService;
        this.venueService = venueService;
        this.mapper = mapper;
    }

    public MatchSummaryResponse create(MatchRequest request) {
        Team teamA = teamService.getTeam(request.teamAId());
        Team teamB = teamService.getTeam(request.teamBId());

        Match match = new Match();
        match.setTeamA(teamA);
        match.setTeamB(teamB);
        match.setFormat(request.format());
        match.setStatus(request.status() != null ? request.status() : MatchStatus.SCHEDULED);
        match.setScheduledAt(request.scheduledAt());
        match.setTossWinner(request.tossWinner());
        match.setTossDecision(request.tossDecision());

        if (request.seriesId() != null) {
            Series series = seriesService.getSeries(request.seriesId());
            match.setSeries(series);
        }
        if (request.venueId() != null) {
            Venue venue = venueService.getVenue(request.venueId());
            match.setVenue(venue);
        }

        return mapper.toMatchSummary(matchRepository.save(match));
    }

    @Transactional(readOnly = true)
    public List<MatchSummaryResponse> findAll() {
        return matchRepository.findAll().stream().map(mapper::toMatchSummary).toList();
    }

    @Transactional(readOnly = true)
    public List<MatchSummaryResponse> findLive() {
        return matchRepository.findLiveMatches().stream().map(mapper::toMatchSummary).toList();
    }

    @Transactional(readOnly = true)
    public List<MatchSummaryResponse> findByStatus(MatchStatus status) {
        return matchRepository.findByStatus(status).stream()
                .map(mapper::toMatchSummary)
                .toList();
    }

    @Transactional(readOnly = true)
    public MatchSummaryResponse findById(Long id) {
        return mapper.toMatchSummary(getMatch(id));
    }

    @Transactional(readOnly = true)
    public List<InningsResponse> getScorecard(Long matchId) {
        getMatch(matchId);
        return inningsRepository.findByMatchIdOrderByInningsNumberAsc(matchId).stream()
                .map(mapper::toInningsResponse)
                .toList();
    }

    public MatchSummaryResponse updateStatus(Long id, MatchStatus status, String resultSummary) {
        Match match = getMatch(id);
        match.setStatus(status);
        if (resultSummary != null) {
            match.setResultSummary(resultSummary);
        }
        return mapper.toMatchSummary(matchRepository.save(match));
    }

    public Match getMatch(Long id) {
        return matchRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found: " + id));
    }
}
