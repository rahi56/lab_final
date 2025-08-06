package com.example.banglaquiz.daos;

import com.example.banglaquiz.entities.Question;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class QuestionDAO {
    @PersistenceContext
    private EntityManager em;

    public List<Question> getRandomQuestions(int count, String language, String type) {
        return em.createQuery(
                        "SELECT q FROM Question q WHERE q.language = :lang AND q.questionType = :type " +
                                "ORDER BY RAND()", Question.class)
                .setParameter("lang", language)
                .setParameter("type", type)
                .setMaxResults(count)
                .getResultList();
    }
}