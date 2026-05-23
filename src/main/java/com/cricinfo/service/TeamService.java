package com.cricinfo.service;

import com.cricinfo.domain.entity.Team;
import com.cricinfo.dto.TeamRequest;
import com.cricinfo.dto.TeamResponse;
import com.cricinfo.exception.ResourceNotFoundException;
import com.cricinfo.mapper.CricketMapper;
import com.cricinfo.repository.TeamRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TeamService {

    private final TeamRepository teamRepository;
    private final CricketMapper mapper;

    public TeamService(TeamRepository teamRepository, CricketMapper mapper) {
        this.teamRepository = teamRepository;
        this.mapper = mapper;
    }

    public TeamResponse create(TeamRequest request) {
        Team team = new Team(request.name(), request.shortName(), request.country());
        return mapper.toTeamResponse(teamRepository.save(team));
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> findAll() {
        return teamRepository.findAll().stream().map(mapper::toTeamResponse).toList();
    }

    @Transactional(readOnly = true)
    public TeamResponse findById(Long id) {
        return mapper.toTeamResponse(getTeam(id));
    }

    public Team getTeam(Long id) {
        return teamRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + id));
    }
}
