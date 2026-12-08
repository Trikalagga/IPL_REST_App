package com.tka;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerDao extends JpaRepository<Player, Integer> {

    List<Player> findByNameContainingIgnoreCase(String name);

    List<Player> findByCategoryIgnoreCase(String category);

    List<Player> findByTeamNameIgnoreCase(String teamName);

    List<Player> findByScore(int score);

    List<Player> findByScoreGreaterThan(int score);

    List<Player> findByScoreLessThan(int score);

    List<Player> findByScoreBetween(int min, int max);

    List<Player> findAllByOrderByScoreAsc();

    List<Player> findAllByOrderByScoreDesc();

    List<Player> findAllByOrderByWicketsDesc();

    List<Player> findAllByOrderByWicketsAsc();

    List<Player> findAllByOrderByCatchesDesc();

    List<Player> findAllByOrderByCatchesAsc();

    long countByCategoryIgnoreCase(String category);

    long countByTeamNameIgnoreCase(String teamName);

    List<Player> findByCategoryIgnoreCaseAndTeamNameIgnoreCase(
            String category, String teamName);

    @Query("SELECT p FROM Player p WHERE p.score = (SELECT MAX(p2.score) FROM Player p2)")
    List<Player> findPlayerWithHighestScore();

    @Query("SELECT p FROM Player p WHERE p.score = (SELECT MIN(p2.score) FROM Player p2)")
    List<Player> findPlayerWithLowestScore();
}