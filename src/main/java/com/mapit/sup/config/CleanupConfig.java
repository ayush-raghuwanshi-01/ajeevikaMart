//package com.mapit.sup.config;
//
//import jakarta.annotation.PreDestroy;
//import org.springframework.stereotype.Component;
//
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.util.Enumeration;
//
//@Component
//public class CleanupConfig {
//
//    @PreDestroy
//    public void cleanup() {
//
//        // 1. Deregister JDBC drivers
//        try {
//            Enumeration<Driver> drivers = DriverManager.getDrivers();
//            while (drivers.hasMoreElements()) {
//                Driver driver = drivers.nextElement();
//                DriverManager.deregisterDriver(driver);
//                System.out.println("Deregistered: " + driver);
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        // 2. Try stopping MySQL cleanup thread (if present)
//        try {
//            Class<?> clazz = Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread");
//            clazz.getMethod("checkedShutdown").invoke(null);
//            System.out.println("MySQL cleanup thread stopped");
//        } catch (ClassNotFoundException e) {
//            // ignore (class not present)
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}