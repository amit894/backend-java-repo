package com.cricinfo.service;

import com.cricinfo.domain.entity.Player;
import com.cricinfo.domain.entity.Team;
import com.cricinfo.dto.PlayerRequest;
import com.cricinfo.dto.PlayerResponse;
import com.cricinfo.exception.ResourceNotFoundException;
import com.cricinfo.mapper.CricketMapper;
import com.cricinfo.repository.PlayerRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final TeamService teamService;
    private final CricketMapper mapper;

    public PlayerService(
            PlayerRepository playerRepository, TeamService teamService, CricketMapper mapper) {
        this.playerRepository = playerRepository;
        this.teamService = teamService;
        this.mapper = mapper;
    }

    public PlayerResponse create(PlayerRequest request) {
        Team team = teamService.getTeam(request.teamId());
        Player player = new Player();
        player.setFullName(request.fullName());
        player.setDisplayName(request.displayName());
        player.setRole(request.role());
        player.setBattingStyle(request.battingStyle());
        player.setBowlingStyle(request.bowlingStyle());
        player.setTeam(team);
        return mapper.toPlayerResponse(playerRepository.save(player));
    }

    @Transactional(readOnly = true)
    public List<PlayerResponse> findAll() {
        return playerRepository.findAll().stream().map(mapper::toPlayerResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<PlayerResponse> findByTeam(Long teamId) {
        return playerRepository.findByTeamId(teamId).stream()
                .map(mapper::toPlayerResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PlayerResponse findById(Long id) {
        return mapper.toPlayerResponse(getPlayer(id));
    }

    public Player getPlayer(Long id) {
        return playerRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found: " + id));
    }
}
