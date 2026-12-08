package com.tka;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PlayerService {

    @Autowired
    PlayerDao playerDao;

    // 1. Add Player
    public Player addPlayer(Player p) {
        return playerDao.save(p);
    }

    // 2. Update Player
    public Player updatePlayer(Player p) {
        return playerDao.save(p);
    }

    // 3. Get Player By ID
    public Optional<Player> getPlayerById(int pid) {
        return playerDao.findById(pid);
    }

    // 4. Get All Players
    public List<Player> getAllPlayers() {
        return playerDao.findAll();
    }

    // 5. Delete Player
    public String deletePlayer(int pid) {
        playerDao.deleteById(pid);
        return "Player deleted successfully";
    }

    // 6. Get Player By Name
    public List<Player> getPlayerByName(String name) {
        return playerDao.findByNameContainingIgnoreCase(name);
    }

    // 7. Get Players By Category
    public List<Player> getPlayersByCategory(String category) {
        return playerDao.findByCategoryIgnoreCase(category);
    }

    // 8. Get Players By Team
    public List<Player> getPlayersByTeam(String teamName) {
        return playerDao.findByTeamNameIgnoreCase(teamName);
    }

    // 9. Get Player By Score
    public List<Player> getPlayerByScore(int score) {
        return playerDao.findByScore(score);
    }

    // 10. Players Above Score
    public List<Player> getPlayersAboveScore(int score) {
        return playerDao.findByScoreGreaterThan(score);
    }

    // 11. Players Below Score
    public List<Player> getPlayersBelowScore(int score) {
        return playerDao.findByScoreLessThan(score);
    }

    // 12. Players Within Score Range
    public List<Player> getPlayersByScoreRange(int min, int max) {
        return playerDao.findByScoreBetween(min, max);
    }

    // 13. Highest Score Player
    public List<Player> getHighestScorePlayer() {
        return playerDao.findPlayerWithHighestScore();
    }

    // 14. Lowest Score Player
    public List<Player> getLowestScorePlayer() {
        return playerDao.findPlayerWithLowestScore();
    }

    // 15. Sort By Score Ascending
    public List<Player> getPlayersSortedByScore() {
        return playerDao.findAllByOrderByScoreAsc();
    }

    // 16. Sort By Score Descending
    public List<Player> getPlayersSortedByScoreDesc() {
        return playerDao.findAllByOrderByScoreDesc();
    }

    // 17. Player With Most Wickets
    public List<Player> getPlayerWithMostWickets() {
        return playerDao.findAllByOrderByWicketsDesc();
    }

    // 18. Player With Least Wickets
    public List<Player> getPlayerWithLeastWickets() {
        return playerDao.findAllByOrderByWicketsAsc();
    }

    // 19. Player With Most Catches
    public List<Player> getPlayerWithMostCatches() {
        return playerDao.findAllByOrderByCatchesDesc();
    }

    // 20. Player With Least Catches
    public List<Player> getPlayerWithLeastCatches() {
        return playerDao.findAllByOrderByCatchesAsc();
    }

    // 21. Total Players
    public long getTotalPlayers() {
        return playerDao.count();
    }

    // 22. Player Count By Category
    public long getPlayerCountByCategory(String category) {
        return playerDao.countByCategoryIgnoreCase(category);
    }

    // 23. Player Count By Team
    public long getPlayerCountByTeam(String teamName) {
        return playerDao.countByTeamNameIgnoreCase(teamName);
    }

    // 24. Search By Category And Team
    public List<Player> searchPlayers(String category, String teamName) {
        return playerDao.findByCategoryIgnoreCaseAndTeamNameIgnoreCase(
                category, teamName);
    }

    // 25. Pagination
    public Page<Player> getPlayersPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return playerDao.findAll(pageable);
    }
}