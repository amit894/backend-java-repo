package com.cricinfo.repository;

import com.cricinfo.domain.entity.Match;
import com.cricinfo.domain.enums.MatchStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MatchRepository extends JpaRepository<Match, Long> {

    List<Match> findByStatus(MatchStatus status);

    List<Match> findBySeriesId(Long seriesId);

    @Query("SELECT m FROM Match m WHERE m.status = 'LIVE' OR m.status = 'INNINGS_BREAK'")
    List<Match> findLiveMatches();
}
