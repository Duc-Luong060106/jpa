package com.jpa.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class DBUtil {
    private static final EntityManagerFactory emf;
    static {
        Map<String, Object> properties = new HashMap<>();

        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPass = System.getenv("DB_PASS");

        if (dbUrl == null || dbUser == null || dbPass == null) {
            dbUrl = "jdbc:postgresql://localhost:5432/murach_jpa";
            dbUser = "postgres";
            dbPass = "12345";
        }
        properties.put("jakarta.persistence.jdbc.url", dbUrl);
        properties.put("jakarta.persistence.jdbc.user", dbUser);
        properties.put("jakarta.persistence.jdbc.password", dbPass);
        properties.put(
                "jakarta.persistence.jdbc.driver",
                "org.postgresql.Driver"
        );

        emf = Persistence.createEntityManagerFactory(
                "emailListPU",
                properties
        );
    }
    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
