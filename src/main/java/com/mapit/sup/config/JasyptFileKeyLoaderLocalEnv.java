/*
 * package com.mapit.sup.config;
 * 
 * import java.nio.charset.StandardCharsets; import java.nio.file.Files; import
 * java.nio.file.Paths;
 * 
 *//**
	 * 
	 * @author Manoj Sethiya
	 *//*
		 * public final class JasyptFileKeyLoaderLocalEnv {
		 * 
		 * static { try { // 1️⃣ System property override String path =
		 * System.getProperty("jasypt.key.path");
		 * 
		 * // 2️⃣ Tomcat external config if (path == null) { String catalinaBase =
		 * System.getProperty("catalina.base"); if (catalinaBase != null) { path =
		 * catalinaBase + "/conf/secret/jasypt.key"; } }
		 * 
		 * // 3️⃣ Local fallback (STS / dev) if (path == null) { path =
		 * System.getProperty("user.home") + "/jasypt.key"; }
		 * 
		 * byte[] bytes = Files.readAllBytes(Paths.get(path)); String key = new
		 * String(bytes, StandardCharsets.UTF_8).trim();
		 * 
		 * System.setProperty("JASYPT_KEY", key);
		 * 
		 * } catch (Exception e) { throw new
		 * RuntimeException("Failed to load Jasypt encryption key", e); } } }
		 */