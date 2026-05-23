package com.cricinfo.repository;

import com.cricinfo.domain.entity.Innings;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InningsRepository extends JpaRepository<Innings, Long> {

    List<Innings> findByMatchIdOrderByInningsNumberAsc(Long matchId);
}
