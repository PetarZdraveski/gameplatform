package org.example.repository;

import org.example.model.MatchParticipant;
import org.example.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MatchParticipantRepository extends JpaRepository<MatchParticipant, Long> {
    List<MatchParticipant> findByPlayer(Player player);

    @Query("SELECT mp FROM MatchParticipant mp WHERE mp.match.id = :matchId")
    List<MatchParticipant> findByMatchId(@Param("matchId") Long matchId);
}
