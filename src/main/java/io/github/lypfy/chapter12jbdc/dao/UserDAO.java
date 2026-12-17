package io.github.lypfy.chapter12jbdc.dao;

import java.util.function.Consumer;

import io.github.lypfy.chapter12jbdc.model.User;
import io.github.lypfy.chapter12jbdc.util.DBUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

public class UserDAO {

    public static void insert(User user) {
        executeInTransaction(em -> em.persist(user));
    }

    public static void update(User user) {
        executeInTransaction(em -> em.merge(user));
    }

    public static void delete(User user) {
        executeInTransaction(em -> em.remove(em.merge(user)));
    }

    public static User selectUser(String email) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        String qString = "SELECT u FROM User u WHERE u.email = :email";
        TypedQuery<User> q = em.createQuery(qString, User.class);
        q.setParameter("email", email);
        try {
            return q.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    public static boolean emailExists(String email) {
        return selectUser(email) != null;
    }

    private static void executeInTransaction(Consumer<EntityManager> action) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        trans.begin();
        try {
            action.accept(em);
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
