package com.cricinfo.mapper;

import com.cricinfo.domain.entity.BattingScorecard;
import com.cricinfo.domain.entity.BowlingScorecard;
import com.cricinfo.domain.entity.Commentary;
import com.cricinfo.domain.entity.Innings;
import com.cricinfo.domain.entity.Match;
import com.cricinfo.domain.entity.Player;
import com.cricinfo.domain.entity.Series;
import com.cricinfo.domain.entity.Team;
import com.cricinfo.domain.entity.Venue;
import com.cricinfo.dto.BattingLineResponse;
import com.cricinfo.dto.BowlingLineResponse;
import com.cricinfo.dto.CommentaryResponse;
import com.cricinfo.dto.InningsResponse;
import com.cricinfo.dto.MatchSummaryResponse;
import com.cricinfo.dto.PlayerResponse;
import com.cricinfo.dto.SeriesResponse;
import com.cricinfo.dto.TeamResponse;
import com.cricinfo.dto.VenueResponse;
import org.springframework.stereotype.Component;

@Component
public class CricketMapper {

    public TeamResponse toTeamResponse(Team team) {
        return new TeamResponse(team.getId(), team.getName(), team.getShortName(), team.getCountry());
    }

    public PlayerResponse toPlayerResponse(Player player) {
        return new PlayerResponse(
                player.getId(),
                player.getFullName(),
                player.getDisplayName(),
                player.getRole(),
                player.getBattingStyle(),
                player.getBowlingStyle(),
                player.getTeam().getId(),
                player.getTeam().getName());
    }

    public SeriesResponse toSeriesResponse(Series series) {
        return new SeriesResponse(
                series.getId(),
                series.getName(),
                series.getFormat(),
                series.getStartDate(),
                series.getEndDate());
    }

    public VenueResponse toVenueResponse(Venue venue) {
        return new VenueResponse(
                venue.getId(), venue.getName(), venue.getCity(), venue.getCountry(), venue.getCapacity());
    }

    public MatchSummaryResponse toMatchSummary(Match match) {
        return new MatchSummaryResponse(
                match.getId(),
                match.getSeries() != null ? match.getSeries().getName() : null,
                match.getTeamA().getName(),
                match.getTeamB().getName(),
                match.getVenue() != null ? match.getVenue().getName() : null,
                match.getFormat(),
                match.getStatus(),
                match.getScheduledAt(),
                match.getResultSummary(),
                match.getTossWinner(),
                match.getTossDecision());
    }

    public InningsResponse toInningsResponse(Innings innings) {
        return new InningsResponse(
                innings.getId(),
                innings.getInningsNumber(),
                innings.getBattingTeam().getName(),
                innings.getTotalRuns(),
                innings.getTotalWickets(),
                innings.getOversBowled(),
                innings.getExtras(),
                innings.getBattingScorecards().stream().map(this::toBattingLine).toList(),
                innings.getBowlingScorecards().stream().map(this::toBowlingLine).toList());
    }

    public CommentaryResponse toCommentaryResponse(Commentary commentary) {
        return new CommentaryResponse(
                commentary.getId(),
                commentary.getOverNumber(),
                commentary.getBallNumber(),
                commentary.getText(),
                commentary.getRunsOnBall(),
                commentary.isWicket(),
                commentary.getTimestamp());
    }

    private BattingLineResponse toBattingLine(BattingScorecard line) {
        return new BattingLineResponse(
                line.getPlayer().getDisplayName() != null
                        ? line.getPlayer().getDisplayName()
                        : line.getPlayer().getFullName(),
                line.getRuns(),
                line.getBallsFaced(),
                line.getFours(),
                line.getSixes(),
                line.getDismissal(),
                line.getDismissedBy(),
                line.isNotOut());
    }

    private BowlingLineResponse toBowlingLine(BowlingScorecard line) {
        return new BowlingLineResponse(
                line.getPlayer().getDisplayName() != null
                        ? line.getPlayer().getDisplayName()
                        : line.getPlayer().getFullName(),
                line.getOvers(),
                line.getMaidens(),
                line.getRunsConceded(),
                line.getWickets());
    }
}
