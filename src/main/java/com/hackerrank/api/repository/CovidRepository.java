package com.hackerrank.api.repository;

import com.hackerrank.api.model.Covid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CovidRepository extends JpaRepository<Covid, Long> {

    @Query("SELECT c FROM Covid c ORDER BY c.death DESC")
    List<Covid> findTop5ByOrderByDeathDesc();

    @Query("SELECT c FROM Covid c ORDER BY c.active DESC")
    List<Covid> findTop5ByOrderByActiveDesc();

    @Query("SELECT c FROM Covid c ORDER BY c.recovered DESC")
    List<Covid> findTop5ByOrderByRecoveredDesc();

    @Query("SELECT SUM(c.death) FROM Covid c")
    Long sumDeath();

    @Query("SELECT SUM(c.active) FROM Covid c")
    Long sumActive();

    @Query("SELECT SUM(c.recovered) FROM Covid c")
    Long sumRecovered();
}
