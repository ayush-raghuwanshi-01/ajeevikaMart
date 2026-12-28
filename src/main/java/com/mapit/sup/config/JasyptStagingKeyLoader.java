//package com.mapit.sup.config;
//
//import java.nio.charset.StandardCharsets;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//
//public final class JasyptStagingKeyLoader {
//
//    static {
//        try {
//            String path = null;
//
//            // 1️⃣ Shared secrets (Linux)
//            if (Files.exists(Paths.get("/data/aajiveeka/secrets/jasypt.key"))) {
//                path = "/data/aajiveeka/secrets/jasypt.key";
//            }
//
//            // 2️⃣ Tomcat conf (Windows/Linux)
//            if (path == null) {
//                String catalinaBase = System.getProperty("catalina.base");
//                if (catalinaBase != null) {
//                    String tomcatPath = catalinaBase + "/conf/secret/jasypt.key";
//                    if (Files.exists(Paths.get(tomcatPath))) {
//                        path = tomcatPath;
//                    }
//                }
//            }
//
//            if (path == null) {
//                throw new IllegalStateException("Jasypt key NOT FOUND in STAGING");
//            }
//
//            String key = new String(
//                    Files.readAllBytes(Paths.get(path)),
//                    StandardCharsets.UTF_8
//            ).trim();
//
//            System.setProperty("JASYPT_KEY", key);
//
//            System.out.println("✅ Jasypt key loaded for STAGING");
//
//        } catch (Exception e) {
//            throw new RuntimeException("❌ Unable to load Jasypt key (STAGING)", e);
//        }
//    }
//
//    public JasyptStagingKeyLoader() {}
//}
