package com.mapit.sup.config;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

@WebListener
public class CleanupListener implements ServletContextListener {

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        // ✅ 1. Stop MySQL thread via reflection (NO direct import)
        try {
            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            Class<?> clazz = Class.forName(
                "com.mysql.cj.jdbc.AbandonedConnectionCleanupThread",
                true,
                cl
            );
            clazz.getMethod("checkedShutdown").invoke(null);
            System.out.println("MySQL cleanup thread stopped");
        } catch (Throwable t) {
            System.out.println("Cleanup thread not found / already stopped");
        }

        // ✅ 2. Deregister JDBC drivers
        try {
            Enumeration<Driver> drivers = DriverManager.getDrivers();
            while (drivers.hasMoreElements()) {
                Driver driver = drivers.nextElement();
                DriverManager.deregisterDriver(driver);
                System.out.println("Deregistered: " + driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("CleanupListener initialized");
    }
}