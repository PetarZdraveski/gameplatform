package org.example.service;

import org.example.model.EloHistory;
import org.example.model.Match;
import org.example.model.MatchParticipant;
import org.example.model.Player;
import org.example.repository.EloHistoryRepository;
import org.example.repository.MatchParticipantRepository;
import org.example.repository.MatchRepository;
import org.example.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MatchService {

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private MatchParticipantRepository matchParticipantRepository;

    @Autowired
    private EloHistoryRepository eloHistoryRepository;

    private static final double K_FACTOR = 32.0;

    public Match recordMatch(Long winnerId, Long loserId, int winnerKills,
                             int winnerDeaths, int loserKills, int loserDeaths) {

        Player winner = playerRepository.findById(winnerId)
                .orElseThrow(() -> new RuntimeException("Winner not found"));
        Player loser = playerRepository.findById(loserId)
                .orElseThrow(() -> new RuntimeException("Loser not found"));

        double expectedWinner = 1.0 / (1.0 + Math.pow(10,
                (loser.getEloRating() - winner.getEloRating()) / 400.0));
        double expectedLoser = 1.0 - expectedWinner;

        double winnerRatingChange = K_FACTOR * (1.0 - expectedWinner);
        double loserRatingChange = K_FACTOR * (0.0 - expectedLoser);

        winner.setEloRating(winner.getEloRating() + winnerRatingChange);
        winner.setWins(winner.getWins() + 1);
        winner.setKills(winner.getKills() + winnerKills);
        winner.setDeaths(winner.getDeaths() + winnerDeaths);

        loser.setEloRating(loser.getEloRating() + loserRatingChange);
        loser.setLosses(loser.getLosses() + 1);
        loser.setKills(loser.getKills() + loserKills);
        loser.setDeaths(loser.getDeaths() + loserDeaths);

        playerRepository.save(winner);
        playerRepository.save(loser);

        Match match = new Match();
        matchRepository.save(match);

        MatchParticipant winnerParticipant = new MatchParticipant();
        winnerParticipant.setMatch(match);
        winnerParticipant.setPlayer(winner);
        winnerParticipant.setKills(winnerKills);
        winnerParticipant.setDeaths(winnerDeaths);
        winnerParticipant.setWon(true);
        winnerParticipant.setRatingChange(winnerRatingChange);

        MatchParticipant loserParticipant = new MatchParticipant();
        loserParticipant.setMatch(match);
        loserParticipant.setPlayer(loser);
        loserParticipant.setKills(loserKills);
        loserParticipant.setDeaths(loserDeaths);
        loserParticipant.setWon(false);
        loserParticipant.setRatingChange(loserRatingChange);

        matchParticipantRepository.save(winnerParticipant);
        matchParticipantRepository.save(loserParticipant);

        // Save ELO history for both players
        EloHistory winnerHistory = new EloHistory();
        winnerHistory.setPlayer(winner);
        winnerHistory.setEloRating(winner.getEloRating());
        winnerHistory.setMatchId(match.getId());
        eloHistoryRepository.save(winnerHistory);

        EloHistory loserHistory = new EloHistory();
        loserHistory.setPlayer(loser);
        loserHistory.setEloRating(loser.getEloRating());
        loserHistory.setMatchId(match.getId());
        eloHistoryRepository.save(loserHistory);

        return match;
    }

    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    public List<MatchParticipant> getMatchHistory(Player player) {
        return matchParticipantRepository.findByPlayer(player);
    }

    public List<EloHistory> getEloHistory(Player player) {
        return eloHistoryRepository.findByPlayerOrderByRecordedAtAsc(player);
    }
}
