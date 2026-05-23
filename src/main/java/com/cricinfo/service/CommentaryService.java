package com.cricinfo.service;

import com.cricinfo.domain.entity.Commentary;
import com.cricinfo.domain.entity.Match;
import com.cricinfo.dto.CommentaryRequest;
import com.cricinfo.dto.CommentaryResponse;
import com.cricinfo.mapper.CricketMapper;
import com.cricinfo.repository.CommentaryRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CommentaryService {

    private final CommentaryRepository commentaryRepository;
    private final MatchService matchService;
    private final CricketMapper mapper;

    public CommentaryService(
            CommentaryRepository commentaryRepository, MatchService matchService, CricketMapper mapper) {
        this.commentaryRepository = commentaryRepository;
        this.matchService = matchService;
        this.mapper = mapper;
    }

    public CommentaryResponse add(CommentaryRequest request) {
        Match match = matchService.getMatch(request.matchId());
        Commentary commentary = new Commentary();
        commentary.setMatch(match);
        commentary.setOverNumber(request.overNumber());
        commentary.setBallNumber(request.ballNumber());
        commentary.setText(request.text());
        commentary.setRunsOnBall(request.runsOnBall());
        commentary.setWicket(request.wicket());
        commentary.setTimestamp(LocalDateTime.now());
        return mapper.toCommentaryResponse(commentaryRepository.save(commentary));
    }

    @Transactional(readOnly = true)
    public List<CommentaryResponse> findByMatch(Long matchId) {
        matchService.getMatch(matchId);
        return commentaryRepository.findByMatchIdOrderByTimestampDesc(matchId).stream()
                .map(mapper::toCommentaryResponse)
                .toList();
    }
}
