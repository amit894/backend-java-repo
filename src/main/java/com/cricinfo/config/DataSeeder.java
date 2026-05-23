package com.cricinfo.config;

import com.cricinfo.domain.entity.BattingScorecard;
import com.cricinfo.domain.entity.BowlingScorecard;
import com.cricinfo.domain.entity.Commentary;
import com.cricinfo.domain.entity.Innings;
import com.cricinfo.domain.entity.Match;
import com.cricinfo.domain.entity.Player;
import com.cricinfo.domain.entity.Series;
import com.cricinfo.domain.entity.Team;
import com.cricinfo.domain.entity.Venue;
import com.cricinfo.domain.enums.BattingStyle;
import com.cricinfo.domain.enums.BowlingStyle;
import com.cricinfo.domain.enums.MatchFormat;
import com.cricinfo.domain.enums.MatchStatus;
import com.cricinfo.domain.enums.PlayerRole;
import com.cricinfo.domain.enums.WicketType;
import com.cricinfo.repository.CommentaryRepository;
import com.cricinfo.repository.InningsRepository;
import com.cricinfo.repository.MatchRepository;
import com.cricinfo.repository.PlayerRepository;
import com.cricinfo.repository.SeriesRepository;
import com.cricinfo.repository.TeamRepository;
import com.cricinfo.repository.VenueRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            TeamRepository teamRepository,
            PlayerRepository playerRepository,
            SeriesRepository seriesRepository,
            VenueRepository venueRepository,
            MatchRepository matchRepository,
            InningsRepository inningsRepository,
            CommentaryRepository commentaryRepository) {
        return args -> {
            if (teamRepository.count() > 0) {
                return;
            }

            Team india = teamRepository.save(new Team("India", "IND", "India"));
            Team australia = teamRepository.save(new Team("Australia", "AUS", "Australia"));
            Team england = teamRepository.save(new Team("England", "ENG", "England"));

            savePlayer(playerRepository, "Virat Kohli", "V Kohli", PlayerRole.BATSMAN, india);
            Player bumrah = savePlayer(playerRepository, "Jasprit Bumrah", "Bumrah", PlayerRole.BOWLER, india);
            Player smith = savePlayer(playerRepository, "Steve Smith", "Smith", PlayerRole.BATSMAN, australia);
            savePlayer(playerRepository, "Mitchell Starc", "Starc", PlayerRole.BOWLER, australia);

            Series series = seriesRepository.save(new Series(
                    "Border-Gavaskar Trophy 2025",
                    MatchFormat.TEST,
                    LocalDate.of(2025, 2, 1),
                    LocalDate.of(2025, 3, 15)));

            Venue venue = venueRepository.save(new Venue("Melbourne Cricket Ground", "Melbourne", "Australia", 100024));

            Match match = new Match();
            match.setSeries(series);
            match.setTeamA(india);
            match.setTeamB(australia);
            match.setVenue(venue);
            match.setFormat(MatchFormat.TEST);
            match.setStatus(MatchStatus.LIVE);
            match.setScheduledAt(LocalDateTime.now().minusHours(4));
            match.setTossWinner("Australia");
            match.setTossDecision("bat");
            match = matchRepository.save(match);

            Innings innings = new Innings();
            innings.setMatch(match);
            innings.setBattingTeam(australia);
            innings.setInningsNumber(1);
            innings.setTotalRuns(287);
            innings.setTotalWickets(4);
            innings.setOversBowled(78.3);
            innings.setExtras("12nb 3w 5lb");

            innings.getBattingScorecards().add(
                    battingLine(innings, smith, 112, 198, 14, 1, WicketType.NOT_OUT, true));

            BowlingScorecard bumrahCard = bowlingLine(innings, bumrah, 22.0, 6, 58, 2);
            innings.getBowlingScorecards().add(bumrahCard);

            inningsRepository.save(innings);

            Commentary c1 = new Commentary();
            c1.setMatch(match);
            c1.setOverNumber(78);
            c1.setBallNumber(3);
            c1.setText("Smith drives through cover for a classy four!");
            c1.setRunsOnBall(4);
            c1.setWicket(false);
            c1.setTimestamp(LocalDateTime.now().minusMinutes(2));
            commentaryRepository.save(c1);

            Commentary c2 = new Commentary();
            c2.setMatch(match);
            c2.setOverNumber(78);
            c2.setBallNumber(2);
            c2.setText("Bumrah beats the bat with a ripper — no run.");
            c2.setRunsOnBall(0);
            c2.setWicket(false);
            c2.setTimestamp(LocalDateTime.now().minusMinutes(5));
            commentaryRepository.save(c2);
        };
    }

    private Player savePlayer(
            PlayerRepository repo,
            String fullName,
            String displayName,
            PlayerRole role,
            Team team) {
        Player player = new Player();
        player.setFullName(fullName);
        player.setDisplayName(displayName);
        player.setRole(role);
        player.setBattingStyle(BattingStyle.RIGHT_HAND);
        player.setBowlingStyle(role == PlayerRole.BOWLER ? BowlingStyle.RIGHT_ARM_FAST : null);
        player.setTeam(team);
        return repo.save(player);
    }

    private BattingScorecard battingLine(
            Innings innings,
            Player player,
            int runs,
            int balls,
            int fours,
            int sixes,
            WicketType dismissal,
            boolean notOut) {
        BattingScorecard line = new BattingScorecard();
        line.setInnings(innings);
        line.setPlayer(player);
        line.setRuns(runs);
        line.setBallsFaced(balls);
        line.setFours(fours);
        line.setSixes(sixes);
        line.setDismissal(dismissal);
        line.setNotOut(notOut);
        return line;
    }

    private BowlingScorecard bowlingLine(
            Innings innings, Player player, double overs, int maidens, int runs, int wickets) {
        BowlingScorecard line = new BowlingScorecard();
        line.setInnings(innings);
        line.setPlayer(player);
        line.setOvers(overs);
        line.setMaidens(maidens);
        line.setRunsConceded(runs);
        line.setWickets(wickets);
        return line;
    }
}
