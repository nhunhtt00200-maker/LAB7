package com.example.Dao;

import jakarta.persistence.EntityManager;
import java.util.List;

import com.example.Entity.User;


public class UserManager {

    public User findById(String id) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }

    public User login(String id, String password) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT o FROM User o WHERE o.id = :id AND o.password = :pw";
            var query = em.createQuery(jpql, User.class);
            query.setParameter("id", id);
            query.setParameter("pw", password);

            var list = query.getResultList();
            return list.isEmpty() ? null : list.get(0);
        } finally {
            em.close();
        }
    }

    public List<User> findAll() {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            return em.createQuery("SELECT o FROM User o", User.class).getResultList();
        } finally {
            em.close();
        }
    }

}