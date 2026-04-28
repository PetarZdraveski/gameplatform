package org.example.service;

import org.example.model.Player;
import org.example.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Random;

@Service
public class DataSimulator {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private MatchService matchService;

    private static final String[] USERNAMES = {
            "ShadowStrike", "BlazeFury", "IceSniper", "ThunderWolf",
            "NightHawk", "StormRider", "PhantomX", "CrimsonBlade",
            "VoidHunter", "SteelGhost", "FireDragon", "ArcLight",
            "DarkMatter", "SwiftArrow", "IronFist", "QuantumRage"
    };

    public String simulateData() {
        Random random = new Random();

        // Create players if they don't exist
        for (int i = 0; i < USERNAMES.length; i++) {
            String username = USERNAMES[i];
            if (!playerRepository.existsByUsername(username)) {
                Player player = new Player();
                player.setUsername(username);
                player.setEmail(username.toLowerCase() + "@game.com");
                playerRepository.save(player);
            }
        }

        List<Player> players = playerRepository.findAll();

        // Simulate 50 random matches
        int matchesPlayed = 0;
        for (int i = 0; i < 50; i++) {
            int idx1 = random.nextInt(players.size());
            int idx2 = random.nextInt(players.size());
            if (idx1 == idx2) continue;

            Player p1 = players.get(idx1);
            Player p2 = players.get(idx2);

            int p1Kills = 5 + random.nextInt(20);
            int p1Deaths = 1 + random.nextInt(15);
            int p2Kills = 5 + random.nextInt(20);
            int p2Deaths = 1 + random.nextInt(15);

            // Higher kills = winner
            if (p1Kills >= p2Kills) {
                matchService.recordMatch(p1.getId(), p2.getId(),
                        p1Kills, p1Deaths, p2Kills, p2Deaths);
            } else {
                matchService.recordMatch(p2.getId(), p1.getId(),
                        p2Kills, p2Deaths, p1Kills, p1Deaths);
            }
            matchesPlayed++;
        }

        return "Simulation complete! Created " + players.size() +
                " players and " + matchesPlayed + " matches.";
    }
}
