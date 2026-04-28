package org.example.repository;

import org.example.model.EloHistory;
import org.example.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EloHistoryRepository extends JpaRepository<EloHistory, Long> {
    List<EloHistory> findByPlayerOrderByRecordedAtAsc(Player player);
}
