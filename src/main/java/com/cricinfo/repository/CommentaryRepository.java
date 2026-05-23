package com.cricinfo.repository;

import com.cricinfo.domain.entity.Commentary;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentaryRepository extends JpaRepository<Commentary, Long> {

    List<Commentary> findByMatchIdOrderByTimestampDesc(Long matchId);
}
