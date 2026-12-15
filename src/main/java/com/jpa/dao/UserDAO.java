package com.jpa.dao;

import jakarta.persistence.*;
import com.jpa.util.DBUtil;
import com.jpa.model.User;

public class UserDAO {
    public static User selectUser(String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        String qString = "SELECT u FROM User u " +
                "WHERE u.email = :email";
        TypedQuery<User> q = em.createQuery(qString, User.class);
        q.setParameter("email", email);

        User user = null;
        try {
            user = q.getSingleResult();
        } catch (NoResultException e) {
            System.out.println(e);
        } finally {
            em.close();
        }
        return user;
    }
    public static void insert(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();

        try {
            System.out.println("=== START INSERT USER ===");

            trans.begin();
            System.out.println("Transaction started");

            em.persist(user);
            System.out.println("User persisted");

            trans.commit();
            System.out.println("Transaction committed successfully");

        } catch (Exception ex) {

            System.err.println("=== INSERT FAILED ===");
            ex.printStackTrace();

            if (trans.isActive()) {
                trans.rollback();
            }

            throw new RuntimeException(ex);

        } finally {
            em.close();
        }
    }
    public static void update(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.merge(user);
            trans.commit();
        } catch (Exception ex) {
            trans.rollback();
        } finally {
            em.close();
        }
    }
    public static void delete(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.remove(em.merge(user));
            trans.commit();
        } catch (Exception ex) {
            trans.rollback();
        } finally {
            em.close();
        }
    }
    public static boolean emailExists(String email) {
        User u = selectUser(email);
        return u != null;
    }

}
