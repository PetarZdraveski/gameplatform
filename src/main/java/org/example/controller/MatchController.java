package org.example.controller;

import org.example.model.Match;
import org.example.service.DataSimulator;
import org.example.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @Autowired
    private DataSimulator dataSimulator;

    @PostMapping
    public ResponseEntity<?> recordMatch(@RequestBody Map<String, Integer> body) {
        try {
            Match match = matchService.recordMatch(
                    body.get("winnerId").longValue(),
                    body.get("loserId").longValue(),
                    body.get("winnerKills"),
                    body.get("winnerDeaths"),
                    body.get("loserKills"),
                    body.get("loserDeaths")
            );
            return ResponseEntity.ok(match);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches() {
        return ResponseEntity.ok(matchService.getAllMatches());
    }

    @PostMapping("/simulate")
    public ResponseEntity<String> simulate() {
        return ResponseEntity.ok(dataSimulator.simulateData());
    }
}
