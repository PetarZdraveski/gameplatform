package org.example.service;

import org.example.model.MatchParticipant;
import org.example.model.Player;
import org.example.repository.MatchParticipantRepository;
import org.example.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private MatchParticipantRepository matchParticipantRepository;

    public Player createPlayer(String username, String email) {
        if (playerRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists: " + username);
        }
        if (playerRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists: " + email);
        }
        Player player = new Player();
        player.setUsername(username);
        player.setEmail(email);
        return playerRepository.save(player);
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Optional<Player> getPlayerById(Long id) {
        return playerRepository.findById(id);
    }

    public Optional<Player> getPlayerByUsername(String username) {
        return playerRepository.findByUsername(username);
    }

    public List<Player> getLeaderboard() {
        List<Player> players = playerRepository.findAll();
        players.sort((a, b) -> Double.compare(b.getEloRating(), a.getEloRating()));
        return players;
    }

    public Map<String, Object> getPlayerStats(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));

        Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("id", player.getId());
        stats.put("username", player.getUsername());
        stats.put("eloRating", player.getEloRating());
        stats.put("wins", player.getWins());
        stats.put("losses", player.getLosses());
        stats.put("kills", player.getKills());
        stats.put("deaths", player.getDeaths());

        int totalGames = player.getWins() + player.getLosses();
        double winRate = totalGames > 0 ? (double) player.getWins() / totalGames * 100 : 0;
        double kdRatio = player.getDeaths() > 0 ? (double) player.getKills() / player.getDeaths() : player.getKills();

        stats.put("totalGames", totalGames);
        stats.put("winRate", Math.round(winRate * 100.0) / 100.0);
        stats.put("kdRatio", Math.round(kdRatio * 100.0) / 100.0);

        return stats;
    }

    public List<Map<String, Object>> getMatchHistory(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));

        List<MatchParticipant> participations = matchParticipantRepository.findByPlayer(player);
        List<Map<String, Object>> history = new java.util.ArrayList<>();

        for (MatchParticipant mp : participations) {
            Map<String, Object> entry = new java.util.HashMap<>();
            entry.put("matchId", mp.getMatch().getId());
            entry.put("playedAt", mp.getMatch().getPlayedAt());
            entry.put("won", mp.isWon());
            entry.put("kills", mp.getKills());
            entry.put("deaths", mp.getDeaths());
            entry.put("ratingChange", Math.round(mp.getRatingChange() * 100.0) / 100.0);
            history.add(entry);
        }

        history.sort((a, b) -> ((Long) b.get("matchId")).compareTo((Long) a.get("matchId")));
        return history;
    }
}