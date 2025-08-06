// src/main/java/com/example/banglaquiz/daos/PlayerDAO.java
package com.example.banglaquiz.daos;

import com.example.banglaquiz.entities.Player;
import jakarta.persistence.*;
import java.util.Optional;

public class PlayerDAO {
    @PersistenceContext(unitName = "quizPU")
    private EntityManager em;

    public Optional<Player> findById(String studentId) {
        try {
            Player player = em.find(Player.class, studentId);
            return Optional.ofNullable(player);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public void save(Player player) {
        em.persist(player);
    }
}