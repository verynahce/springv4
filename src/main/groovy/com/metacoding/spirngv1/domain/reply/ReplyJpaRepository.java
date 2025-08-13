package com.metacoding.spirngv1.domain.reply;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@RequiredArgsConstructor
@Repository
public class ReplyJpaRepository {
    private final EntityManager em;

    public  Reply save(Reply reply) {
        em.persist(reply);
        return reply;

    }

    public void delete(int id) {
        Query query = em.createQuery("delete from Reply where id = :id");
        query.setParameter("id", id);
        query.executeUpdate();

    }

    public Optional<Reply> findByUserId(int userId ,int replyId) {
        Query query = em.createQuery("select r from Reply r where r.user.id = :userId and r.id = :id");
        query.setParameter("userId", userId);
        query.setParameter("id", replyId);
        Reply reply = (Reply)query.getSingleResult();
        return Optional.ofNullable(reply);
    }
}
