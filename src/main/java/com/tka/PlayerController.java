package com.tka;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
public class PlayerController {

    @Autowired
    PlayerService playerService;

    // 1. Add Player
    @PostMapping("/add-player")
    public Player addPlayer(@RequestBody Player p) {
        return playerService.addPlayer(p);
    }

    // 2. Update Player
    @PutMapping("/update-player")
    public Player updatePlayer(@RequestBody Player p) {
        return playerService.updatePlayer(p);
    }

    // 3. Get Player By ID
    @GetMapping("/get-player-by-id/{pid}")
    public Optional<Player> getPlayerById(@PathVariable int pid) {
        return playerService.getPlayerById(pid);
    }

    // 4. Get All Players
    @GetMapping("/get-all-players")
    public List<Player> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    // 5. Delete Player
    @DeleteMapping("/delete-player/{pid}")
    public String deletePlayer(@PathVariable int pid) {
        return playerService.deletePlayer(pid);
    }

    // 6. Get Player By Name
    @GetMapping("/get-player-by-name/{name}")
    public List<Player> getPlayerByName(@PathVariable String name) {
        return playerService.getPlayerByName(name);
    }

    // 7. Get Players By Category
    @GetMapping("/get-players-by-category/{category}")
    public List<Player> getPlayersByCategory(@PathVariable String category) {
        return playerService.getPlayersByCategory(category);
    }

    // 8. Get Players By Team
    @GetMapping("/get-players-by-team/{teamName}")
    public List<Player> getPlayersByTeam(@PathVariable String teamName) {
        return playerService.getPlayersByTeam(teamName);
    }

    // 9. Get Player By Score
    @GetMapping("/get-player-by-score/{score}")
    public List<Player> getPlayerByScore(@PathVariable int score) {
        return playerService.getPlayerByScore(score);
    }

    // 10. Players Above Score
    @GetMapping("/get-players-above-score/{score}")
    public List<Player> getPlayersAboveScore(@PathVariable int score) {
        return playerService.getPlayersAboveScore(score);
    }

    // 11. Players Below Score
    @GetMapping("/get-players-below-score/{score}")
    public List<Player> getPlayersBelowScore(@PathVariable int score) {
        return playerService.getPlayersBelowScore(score);
    }

    // 12. Players By Score Range
    @GetMapping("/get-players-by-score-range/{min}/{max}")
    public List<Player> getPlayersByScoreRange(
            @PathVariable int min, @PathVariable int max) {
        return playerService.getPlayersByScoreRange(min, max);
    }

    // 13. Highest Score Player
    @GetMapping("/get-player-by-highest-score")
    public List<Player> getHighestScorePlayer() {
        return playerService.getHighestScorePlayer();
    }

    // 14. Lowest Score Player
    @GetMapping("/get-player-by-lowest-score")
    public List<Player> getLowestScorePlayer() {
        return playerService.getLowestScorePlayer();
    }

    // 15. Sort By Score Ascending
    @GetMapping("/get-players-sorted-by-score")
    public List<Player> getPlayersSortedByScore() {
        return playerService.getPlayersSortedByScore();
    }

    // 16. Sort By Score Descending
    @GetMapping("/get-players-sorted-by-score-desc")
    public List<Player> getPlayersSortedByScoreDesc() {
        return playerService.getPlayersSortedByScoreDesc();
    }

    // 17. Player With Most Wickets
    @GetMapping("/get-player-with-most-wickets")
    public List<Player> getPlayerWithMostWickets() {
        return playerService.getPlayerWithMostWickets();
    }

    // 18. Player With Least Wickets
    @GetMapping("/get-player-with-least-wickets")
    public List<Player> getPlayerWithLeastWickets() {
        return playerService.getPlayerWithLeastWickets();
    }

    // 19. Player With Most Catches
    @GetMapping("/get-player-with-most-catches")
    public List<Player> getPlayerWithMostCatches() {
        return playerService.getPlayerWithMostCatches();
    }

    // 20. Player With Least Catches
    @GetMapping("/get-player-with-least-catches")
    public List<Player> getPlayerWithLeastCatches() {
        return playerService.getPlayerWithLeastCatches();
    }

    // 21. Total Players
    @GetMapping("/get-total-players")
    public long getTotalPlayers() {
        return playerService.getTotalPlayers();
    }

    // 22. Player Count By Category
    @GetMapping("/get-player-count-by-category/{category}")
    public long getPlayerCountByCategory(@PathVariable String category) {
        return playerService.getPlayerCountByCategory(category);
    }

    // 23. Player Count By Team
    @GetMapping("/get-player-count-by-team/{teamName}")
    public long getPlayerCountByTeam(@PathVariable String teamName) {
        return playerService.getPlayerCountByTeam(teamName);
    }

    // 24. Search Players
    @GetMapping("/search-players")
    public List<Player> searchPlayers(
            @RequestParam String category,
            @RequestParam String teamName) {
        return playerService.searchPlayers(category, teamName);
    }

    // 25. Pagination
    @GetMapping("/get-players-page/{page}/{size}")
    public Page<Player> getPlayersPage(
            @PathVariable int page, @PathVariable int size) {
        return playerService.getPlayersPage(page, size);
    }
}