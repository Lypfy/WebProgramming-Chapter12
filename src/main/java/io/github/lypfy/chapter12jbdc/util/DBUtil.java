package io.github.lypfy.chapter12jbdc.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBUtil {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("chapter12PU");

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
