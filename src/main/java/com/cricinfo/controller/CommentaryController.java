package com.cricinfo.controller;

import com.cricinfo.dto.CommentaryRequest;
import com.cricinfo.dto.CommentaryResponse;
import com.cricinfo.service.CommentaryService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/matches/{matchId}/commentary")
public class CommentaryController {

    private final CommentaryService commentaryService;

    public CommentaryController(CommentaryService commentaryService) {
        this.commentaryService = commentaryService;
    }

    @GetMapping
    public List<CommentaryResponse> getCommentary(@PathVariable Long matchId) {
        return commentaryService.findByMatch(matchId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentaryResponse addCommentary(
            @PathVariable Long matchId, @Valid @RequestBody CommentaryRequest request) {
        CommentaryRequest withMatch = new CommentaryRequest(
                matchId,
                request.overNumber(),
                request.ballNumber(),
                request.text(),
                request.runsOnBall(),
                request.wicket());
        return commentaryService.add(withMatch);
    }
}
