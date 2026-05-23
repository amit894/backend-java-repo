package com.cricinfo.repository;

import com.cricinfo.domain.entity.Series;
import com.cricinfo.domain.enums.MatchFormat;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeriesRepository extends JpaRepository<Series, Long> {

    List<Series> findByFormat(MatchFormat format);
}
