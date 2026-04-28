package org.example.controller;

import org.example.model.EloHistory;
import org.example.model.Player;
import org.example.service.MatchService;
import org.example.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @Autowired
    private MatchService matchService;

    @PostMapping
    public ResponseEntity<?> createPlayer(@RequestBody Map<String, String> body) {
        try {
            Player player = playerService.createPlayer(
                    body.get("username"),
                    body.get("email")
            );
            return ResponseEntity.ok(player);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Player>> getAllPlayers() {
        return ResponseEntity.ok(playerService.getAllPlayers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPlayerById(@PathVariable Long id) {
        return playerService.getPlayerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<List<Player>> getLeaderboard() {
        return ResponseEntity.ok(playerService.getLeaderboard());
    }

    @GetMapping("/{id}/stats")
    public ResponseEntity<?> getPlayerStats(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(playerService.getPlayerStats(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/history")
    public ResponseEntity<?> getMatchHistory(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(playerService.getMatchHistory(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/elo-history")
    public ResponseEntity<?> getEloHistory(@PathVariable Long id) {
        try {
            Player player = playerService.getPlayerById(id)
                    .orElseThrow(() -> new RuntimeException("Player not found"));
            List<EloHistory> history = matchService.getEloHistory(player);
            return ResponseEntity.ok(history);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}


